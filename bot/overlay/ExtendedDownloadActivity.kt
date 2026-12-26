package app.morphe.manager.ui.screen.home

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.Gravity
import android.webkit.CookieManager
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

/**
 * Fenêtre internet séparée, à côté de l’application, en mode WebView.
 *
 * Ce n’est ni le navigateur du téléphone, ni une page intégrée dans le
 * dialogue de patchage, et elle n’atterrit pas directement sur la page
 * après le bouton « Télécharger ». Elle ouvre la page de téléchargement
 * normale : l’utilisateur descend lui-même jusqu’au bouton
 * « Télécharger », appuie dessus manuellement, puis le fichier part dans
 * Téléchargements et Morphe Manager Extended le reprend pour le patch.
 */
class ExtendedDownloadActivity : Activity() {
    private var webView: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val url = intent.getStringExtra(EXTRA_URL).orEmpty()
        val appName = intent.getStringExtra(EXTRA_APP_NAME).orEmpty().ifBlank { "Application" }
        val version = intent.getStringExtra(EXTRA_VERSION).orEmpty()
        val extension = intent.getStringExtra(EXTRA_EXTENSION).orEmpty().ifBlank { "apk" }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.BLACK)
        }
        // Extended 2.8.5 : petit bandeau discret sous la barre d’état, pas de
        // grand bandeau noir cassé ni de gros bouton. Toucher le bandeau
        // revient simplement à l’étape de téléchargement, sans fermer le
        // parcours ni l’application.
        val density = resources.displayMetrics.density
        fun dp(value: Int) = (value * density).toInt()
        val statusBarHeight = resources.getIdentifier(
            "status_bar_height", "dimen", "android"
        ).takeIf { it > 0 }?.let { resources.getDimensionPixelSize(it) } ?: 0
        root.setPadding(0, statusBarHeight, 0, 0)
        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), 0, dp(16), 0)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(44)
            )
            isClickable = true
            isFocusable = true
            setOnClickListener {
                setResult(RESULT_CANCELED)
                finish()
            }
        }
        header.addView(TextView(this).apply {
            text = "‹ Retour sur Morphe Manager Extended"
            setTextColor(Color.WHITE)
            textSize = 14f
            maxLines = 1
            ellipsize = android.text.TextUtils.TruncateAt.END
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
        })
        root.addView(header)

        val webView = WebView(this).also { webView = it }.apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
            )
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.setSupportMultipleWindows(false)
            settings.javaScriptCanOpenWindowsAutomatically = false
            CookieManager.getInstance().setAcceptCookie(true)
            CookieManager.getInstance().setAcceptThirdPartyCookies(this, true)
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(
                    view: WebView,
                    request: android.webkit.WebResourceRequest
                ): Boolean {
                    val target = request.url.toString()
                    // Rester dans cette fenêtre : les liens qui veulent ouvrir
                    // une autre application (TikTok, boutique, intention…)
                    // sont bloqués, la navigation web normale continue.
                    return !(target.startsWith("https://") || target.startsWith("http://"))
                }
            }
            setDownloadListener { downloadUrl, userAgent, contentDisposition, _, _ ->
                val referer = this.url
                val cookie = CookieManager.getInstance().getCookie(downloadUrl)
                val fileName = ("$appName-${version.ifBlank { "recommandée" }}")
                    .replace(Regex("[^A-Za-z0-9._-]"), "_") + ".$extension"
                val request = DownloadManager.Request(Uri.parse(downloadUrl)).apply {
                    setTitle("$appName $version".trim())
                    setDescription("Téléchargement manuel depuis Morphe Manager Extended")
                    setNotificationVisibility(
                        DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
                    )
                    setDestinationInExternalPublicDir(
                        Environment.DIRECTORY_DOWNLOADS, fileName
                    )
                    userAgent?.let { addRequestHeader("User-Agent", it) }
                    cookie?.let { addRequestHeader("Cookie", it) }
                    referer?.let { addRequestHeader("Referer", it) }
                }
                val manager = getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager
                manager.enqueue(request)
                Toast.makeText(
                    this@ExtendedDownloadActivity,
                    "Téléchargement lancé : retour à Morphe Manager Extended, " +
                        "le fichier sera repris automatiquement.",
                    Toast.LENGTH_LONG
                ).show()
                setResult(RESULT_OK)
                finish()
            }
            if (url.isNotBlank()) loadUrl(url)
        }
        root.addView(webView)
        setContentView(root)
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        val view = webView
        if (view != null && view.canGoBack()) {
            view.goBack()
        } else {
            // Retour propre à l’étape de téléchargement : le parcours reste ouvert.
            setResult(RESULT_CANCELED)
            finish()
        }
    }

    companion object {
        const val EXTRA_URL = "extended_download_url"
        const val EXTRA_APP_NAME = "extended_download_app_name"
        const val EXTRA_VERSION = "extended_download_version"
        const val EXTRA_EXTENSION = "extended_download_extension"
    }
}
