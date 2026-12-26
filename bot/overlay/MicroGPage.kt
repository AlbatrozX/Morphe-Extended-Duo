/*
 * Morphe Manager Extended — fork Lucas, non officiel.
 * Section MicroG RE intégrée à l'interface Morphe Manager classique :
 * statut, installation de MicroG RE Lite par défaut (projet de Lucas, téléchargée
 * depuis son GitHub avec empreinte SHA-256 vérifiée), MicroG RE officiel embarqué
 * uniquement en secours dans les paramètres avancés / retour arrière, applications
 * stables, sélection des patchs preview conservée, et accès à la vraie interface
 * Paramètres MicroG.
 */

package app.morphe.manager.ui.screen.microg

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.content.ClipData
import android.content.ClipboardManager
import android.os.Build
import android.os.Environment
import android.provider.Settings
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import app.morphe.manager.domain.installer.InstallerFileProvider
import app.morphe.manager.domain.manager.PreferencesManager
import app.morphe.manager.ui.screen.shared.*
import org.koin.compose.koinInject
import com.composables.icons.materialsymbols.MaterialSymbols
import com.composables.icons.materialsymbols.rounded.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import androidx.activity.ComponentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import java.security.MessageDigest
import java.io.File
import java.net.HttpURLConnection
import java.net.URL

private const val MICROG_PKG = "app.morphe.android.gms"
private const val OLD_MICROG_PKG = "app.revanced.android.gms"
private const val POT_HELPER_PKG = "app.morphe.pot.helper"
private const val OFFICIAL_MANAGER_PKG = "app.morphe.manager"
private const val MICROG_SETTINGS = "org.microg.gms.ui.MainSettingsActivity"
private const val EMBEDDED_ASSET = "microg/microg-re-extended.apk"
private const val EMBEDDED_VERSION = "8.0.0-dev.1"
private const val EMBEDDED_VERSION_CODE = 255070350L
private const val PREFS = "microg_extended"
private const val LITE_FEED_URL = "https://raw.githubusercontent.com/AlbatrozX/MicroG-RE-Lite/main/lite-release.json"
private const val WEEK_MS = 7L * 24 * 60 * 60 * 1000

/** Compare dotted versions ("8.0.0" vs "8.1.0"); ignores suffixes like -dev.1. */
private fun compareDotted(a: String, b: String): Int {
    fun parts(v: String) = v.removePrefix("v").substringBefore("-").split(".").map { it.toIntOrNull() ?: 0 }
    val pa = parts(a); val pb = parts(b)
    for (i in 0 until maxOf(pa.size, pb.size)) {
        val d = (pa.getOrElse(i) { 0 }).compareTo(pb.getOrElse(i) { 0 })
        if (d != 0) return d
    }
    return 0
}

/** Latest MicroG RE Lite from its public feed: (liteVersion, baseVersion, apkUrl, sha256). */
private suspend fun latestLite(): Array<String?> = withContext(Dispatchers.IO) {
    val conn = URL(LITE_FEED_URL).openConnection() as HttpURLConnection
    conn.setRequestProperty("User-Agent", "MorpheManagerExtended")
    conn.connectTimeout = 15000; conn.readTimeout = 15000
    try {
        check(conn.responseCode in 200..299) { "GitHub HTTP ${'$'}{conn.responseCode}" }
        val root = JSONObject(conn.inputStream.bufferedReader().use { it.readText() })
        val asset = root.optJSONArray("assets")?.optJSONObject(0)
        arrayOf(
            root.optString("version").ifBlank { null },
            root.optString("base_version").ifBlank { null },
            asset?.optString("download_url")?.ifBlank { null },
            asset?.optString("sha256")?.ifBlank { null }?.takeIf { it.length == 64 }
        )
    } finally { conn.disconnect() }
}

private const val OFFICIAL_MICROG_CERT_SHA256 = "0b6c9515afb195fac59601696ba0a7907a0b217ccf720b43148427ccf64343e7"
// MicroG RE Lite / Extended signed by Lucas: recognized as a valid variant by
// Morphe Manager Extended, whether installed from here or manually from Files.
private const val LITE_MICROG_CERT_SHA256 = "9421d43c86a4497bdd3b3d9fe89dcee35f39b18195b31ea5ad16621e31c7af5e"
private data class MicroGStatus(
    val installed: Boolean,
    val versionName: String?,
    val versionCode: Long,
    val official: Boolean = false,
    val lite: Boolean = false,
    val addonRole: String? = null
) {
    val recognized: Boolean get() = official || lite
}

private fun readStatus(context: Context, pkg: String = MICROG_PKG): MicroGStatus = try {
    val flags = PackageManager.GET_SIGNING_CERTIFICATES or PackageManager.GET_META_DATA
    val info = if (Build.VERSION.SDK_INT >= 33) {
        context.packageManager.getPackageInfo(pkg, PackageManager.PackageInfoFlags.of(flags.toLong()))
    } else {
        @Suppress("DEPRECATION") context.packageManager.getPackageInfo(pkg, flags)
    }
    // Two recognized variants: official Morphe-signed MicroG RE, and
    // MicroG RE Lite signed by Lucas. Official YouTube/YouTube Music patches
    // still only accept the official certificate, but Lite is a valid,
    // recognized installation here and must not be treated as an error.
    val certs = if (Build.VERSION.SDK_INT >= 28) {
        val si = info.signingInfo
        ((si?.apkContentsSigners?.toList() ?: emptyList()) +
            (si?.signingCertificateHistory?.toList() ?: emptyList()))
    } else {
        @Suppress("DEPRECATION") (info.signatures?.toList() ?: emptyList())
    }
    val hashes = certs.map { sig ->
        MessageDigest.getInstance("SHA-256").digest(sig.toByteArray())
            .joinToString("") { "%02x".format(it) }
    }
    val official = hashes.any { it.equals(OFFICIAL_MICROG_CERT_SHA256, ignoreCase = true) }
    val lite = hashes.any { it.equals(LITE_MICROG_CERT_SHA256, ignoreCase = true) }
    MicroGStatus(true, info.versionName, info.longVersionCode, official, lite,
        info.applicationInfo?.metaData?.getString("com.albatrozx.microg_re_lite.ROLE"))
} catch (_: PackageManager.NameNotFoundException) {
    MicroGStatus(false, null, 0L)
}

private fun openMicroGSettings(context: Context): Boolean =
    openMicroGDestination(context)

/**
 * Ouvre un écran précis des Paramètres MicroG, pas l'accueil.
 * MicroG RE n'expose de deep links URI que pour gcm/checkin/location ;
 * pour les autres écrans on passe les identifiants de destination de son
 * graphe de navigation (résolus dans ses ressources à l'exécution, donc
 * valables quelle que soit la version installée), comme le fait
 * NavDeepLinkBuilder d'AndroidX Navigation. CLEAR_TASK force une création
 * fraîche sans nettoyer la tâche : MainSettingsActivity ne traite les deep
 * links qu'à la création, et MicroG Extended skip le retour direct Morphe Manager Extended.
 */
private fun openMicroGDestination(context: Context, vararg destinationNames: String): Boolean {
    val intent = Intent().apply {
        component = ComponentName(MICROG_PKG, MICROG_SETTINGS)
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        // Lien symbolique Morphe Manager Extended -> sous-paramètre MicroG précis : retour = Morphe Manager Extended, pas l'accueil MicroG
        // (MicroG Extended masque son accueil quand cet extra est présent).
        putExtra("com.albatrozx.morpheextendedduo.DUO_RETURN", true)
    }
    if (destinationNames.isNotEmpty()) {
        val ids = runCatching {
            val res = context.createPackageContext(MICROG_PKG, 0).resources
            val graphId = res.getIdentifier("nav_settings", "id", MICROG_PKG)
            val destIds = destinationNames.map { res.getIdentifier(it, "id", MICROG_PKG) }
            if (graphId == 0 || destIds.any { it == 0 }) null
            else (listOf(graphId) + destIds).toIntArray()
        }.getOrNull() ?: return false
        intent.putExtra("android-support-nav:controller:deepLinkIds", ids)
    }
    return runCatching { context.startActivity(intent); true }.getOrDefault(false)
}

private fun openMicroGGithub(context: Context): Boolean = runCatching {
    context.startActivity(
        Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/MorpheApp/MicroG-RE"))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    )
    true
}.getOrDefault(false)

private fun installApkFile(context: Context, file: File) {
    if (!context.packageManager.canRequestPackageInstalls()) {
        context.startActivity(
            Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:${context.packageName}"))
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
        return
    }
    val uri = InstallerFileProvider.getUriForFile(context, file)
    context.startActivity(
        Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
        }
    )
}

private suspend fun extractEmbedded(context: Context): File = withContext(Dispatchers.IO) {
    val out = File(context.cacheDir, "microg-re-extended-$EMBEDDED_VERSION.apk")
    val expected = runCatching { context.assets.openFd(EMBEDDED_ASSET).use { it.length } }.getOrDefault(-1L)
    if (!out.exists() || out.length() == 0L || (expected > 0 && out.length() != expected)) {
        val tmp = File(context.cacheDir, out.name + ".tmp")
        tmp.delete()
        context.assets.open(EMBEDDED_ASSET).use { input -> tmp.outputStream().use { input.copyTo(it) } }
        check(tmp.length() > 0L && (expected <= 0 || tmp.length() == expected)) { "MicroG embarqué incomplet" }
        out.delete(); check(tmp.renameTo(out)) { "MicroG embarqué : cache impossible" }
    }
    out
}

private suspend fun latestUpstream(): Triple<String, String?, String?> = withContext(Dispatchers.IO) {
    val conn = URL("https://api.github.com/repos/MorpheApp/MicroG-RE/releases?per_page=1")
        .openConnection() as HttpURLConnection
    conn.setRequestProperty("User-Agent", "MorpheManagerExtended")
    conn.setRequestProperty("Accept", "application/vnd.github+json")
    conn.connectTimeout = 15000; conn.readTimeout = 15000
    try {
    check(conn.responseCode in 200..299) { "GitHub HTTP ${conn.responseCode}" }
    val json = conn.inputStream.bufferedReader().use { it.readText() }
    val releases = org.json.JSONArray(json)
    for (i in 0 until releases.length()) {
        val rel: JSONObject = releases.getJSONObject(i)
        val tag = rel.optString("tag_name", "?")
        val assets = rel.optJSONArray("assets") ?: continue
        var best: String? = null
        var digest: String? = null
        for (j in 0 until assets.length()) {
            val a = assets.getJSONObject(j)
            val name = a.optString("name").lowercase()
            if (!name.endsWith(".apk")) continue
            // Official signed noicon arm64 build: the only signature the
            // YouTube / YouTube Music GmsCore check accepts.
            if ("noicon-arm64-v8a" !in name) continue
            best = a.optString("browser_download_url")
            digest = a.optString("digest").removePrefix("sha256:").takeIf { it.length == 64 }
            break
        }
        return@withContext Triple(tag, best, digest)
    }
    Triple("?", null, null)
    } finally { conn.disconnect() }
}

private suspend fun downloadTo(context: Context, url: String, name: String, expectedSha256: String? = null): File = withContext(Dispatchers.IO) {
    val out = File(context.cacheDir, name)
    val tmp = File(context.cacheDir, "$name.tmp"); tmp.delete()
    val conn = URL(url).openConnection() as HttpURLConnection
    conn.setRequestProperty("User-Agent", "MorpheManagerExtended")
    conn.connectTimeout = 20000; conn.readTimeout = 60000
    try {
        check(conn.responseCode in 200..299) { "Téléchargement HTTP ${conn.responseCode}" }
        conn.inputStream.use { input -> tmp.outputStream().use { input.copyTo(it) } }
    } finally { conn.disconnect() }
    check(tmp.length() > 0L) { "Téléchargement vide" }
    if (expectedSha256 != null) {
        val actual = MessageDigest.getInstance("SHA-256").digest(tmp.readBytes())
            .joinToString("") { "%02x".format(it) }
        if (!actual.equals(expectedSha256, true)) { tmp.delete(); error("Empreinte SHA-256 du téléchargement incorrecte") }
    }
    out.delete(); check(tmp.renameTo(out)) { "Cache téléchargement impossible" }
    out
}

/**
 * Installation par défaut quand aucun MicroG n'est installé : MicroG RE Lite,
 * le projet de Lucas lié à son GitHub (AlbatrozX/MicroG-RE-Lite), téléchargée
 * depuis son flux public avec empreinte SHA-256 vérifiée. Jamais le MicroG RE
 * officiel embarqué en silence : celui-ci reste un secours explicite dans les
 * paramètres avancés / retour arrière.
 */
private suspend fun downloadLite(context: Context): File {
    val (liteVer, _, url, sha) = latestLite()
    check(!url.isNullOrBlank()) { "MicroG RE Lite introuvable dans le flux GitHub de Lucas" }
    val name = "microg-re-lite-${liteVer ?: "latest"}.apk"
    return downloadTo(context, url, name, sha)
}

private suspend fun latestPotHelper(): Triple<String, String?, String?> = withContext(Dispatchers.IO) {
    val conn = URL("https://api.github.com/repos/MorpheApp/PotHelper/releases/latest")
        .openConnection() as HttpURLConnection
    conn.setRequestProperty("User-Agent", "MorpheManagerExtended")
    conn.setRequestProperty("Accept", "application/vnd.github+json")
    conn.connectTimeout = 15000; conn.readTimeout = 15000
    try {
        check(conn.responseCode in 200..299) { "GitHub HTTP ${conn.responseCode}" }
        val rel = JSONObject(conn.inputStream.bufferedReader().use { it.readText() })
        val tag = rel.optString("tag_name", "?")
        val assets = rel.optJSONArray("assets")
        var best: String? = null; var digest: String? = null
        if (assets != null) for (j in 0 until assets.length()) {
            val a = assets.getJSONObject(j); val name = a.optString("name").lowercase()
            if (name.startsWith("pot-helper-") && name.endsWith(".apk")) {
                best = a.optString("browser_download_url")
                digest = a.optString("digest").removePrefix("sha256:").takeIf { it.length == 64 }
                break
            }
        }
        Triple(tag, best, digest)
    } finally { conn.disconnect() }
}


/** Extended : derniere APK telechargee detectee dans Telechargements. */
private data class LatestDownloadedApk(val file: File, val label: String, val version: String?)
private fun latestDownloadedApk(context: Context): LatestDownloadedApk? = runCatching {
    @Suppress("DEPRECATION")
    val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
    val file = dir.listFiles().orEmpty()
        .filter { it.isFile && it.extension.lowercase() in listOf("apk","apkm","apks","xapk") }
        .maxByOrNull { it.lastModified() } ?: return null
    val info = context.packageManager.getPackageArchiveInfo(file.absolutePath, 0)
    LatestDownloadedApk(file, info?.packageName ?: file.name, info?.versionName)
}.getOrNull()

/** Extended : preconfiguration optimale, exportable/importable en JSON texte. */
private fun optimalConfigJson(context: Context): String {
    val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
    return JSONObject()
        .put("format", "morphe-manager-extended-config")
        .put("version", 1)
        .put("microg_auto_weekly", prefs.getBoolean("microg_auto_weekly", true))
        .put("guided_download", prefs.getBoolean("guided_download", true))
        .put("recommended_version_auto", prefs.getBoolean("recommended_version_auto", true))
        .put("microg_variant", prefs.getString("microg_variant", "lite-or-official") ?: "lite-or-official")
        .put("pothelper", prefs.getBoolean("pothelper", true))
        .put("patch_mode", prefs.getString("patch_mode", "recommended") ?: "recommended")
        .put("optimize_architecture", true)
        .put("boost_install_ram", true)
        .put("beginner_auto_optimization", true)
        .put("apps_stable_only", true)
        .put("patch_preview_allowed", true)
        .put("expert_mode_default", false)
        .put("auto_select_all_patches", false)
        .put("preselection", "recommended")
        .put("sources", JSONObject()
            .put("manager", "https://github.com/AlbatrozX/Morphe-Manager-Extended")
            .put("microg_lite", "https://github.com/AlbatrozX/MicroG-RE-Lite"))
        .toString(2)
}
private fun applyConfigJson(context: Context, text: String): Boolean = runCatching {
    val root = JSONObject(text)
    require(root.optString("format") == "morphe-manager-extended-config")
    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
        .putBoolean("microg_auto_weekly", root.optBoolean("microg_auto_weekly", true))
        .putBoolean("guided_download", root.optBoolean("guided_download", true))
        .putBoolean("recommended_version_auto", root.optBoolean("recommended_version_auto", true))
        .putString("microg_variant", root.optString("microg_variant", "lite-or-official"))
        .putBoolean("pothelper", root.optBoolean("pothelper", true))
        .putString("patch_mode", root.optString("patch_mode", "recommended"))
        .putBoolean("apps_stable_only", root.optBoolean("apps_stable_only", true))
        .putBoolean("patch_preview_allowed", root.optBoolean("patch_preview_allowed", true))
        .putBoolean("expert_mode_default", root.optBoolean("expert_mode_default", false))
        .putBoolean("auto_select_all_patches", root.optBoolean("auto_select_all_patches", false))
        .putString("preselection", root.optString("preselection", "recommended"))
        .apply()
    true
}.getOrDefault(false)

@Composable
fun MicroGPage(
    bottomBarHeight: Dp,
    modifier: Modifier = Modifier,
    onHeaderHeightChange: (Dp) -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val scrollState = rememberScrollState()
    var status by remember { mutableStateOf(readStatus(context)) }
    var oldStatus by remember { mutableStateOf(readStatus(context, OLD_MICROG_PKG)) }
    var potStatus by remember { mutableStateOf(readStatus(context, POT_HELPER_PKG)) }
    var officialManagerStatus by remember { mutableStateOf(readStatus(context, OFFICIAL_MANAGER_PKG)) }
    var latestApk by remember { mutableStateOf(latestDownloadedApk(context)) }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    val managerPrefs: PreferencesManager = koinInject()
    // Duo 2.0.0 : Morphe Manager stable + MicroG derniere dev, mais la
    // sélection des patchs preview reste disponible dans Sources.
    LaunchedEffect(Unit) {
        managerPrefs.useManagerPrereleases.update(false)
    }

    var showAbout by remember { mutableStateOf(false) }
    var showAdvanced by remember { mutableStateOf(false) }
    var showAddonInfo by remember { mutableStateOf(false) }
    // One update state only: either Lite or official, never both.
    var updateLabel by remember { mutableStateOf<String?>(null) }
    var updateUrl by remember { mutableStateOf<String?>(null) }
    var updateDigest by remember { mutableStateOf<String?>(null) }
    var lastCheck by remember {
        mutableStateOf(context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getLong("last_microg_update_check", 0L))
    }

    suspend fun checkMicroGUpdate(manual: Boolean) {
        val st = readStatus(context)
        if (!st.recognized) { updateLabel = null; updateUrl = null; return }
        runCatching {
            if (st.lite) {
                val (liteVer, baseVer, url, sha) = latestLite()
                val newerBase = baseVer != null && st.versionName != null && compareDotted(baseVer, st.versionName) > 0
                if (newerBase && url != null) {
                    updateLabel = "MicroG RE Lite ${liteVer ?: ""} disponible (base officielle $baseVer)"
                    updateUrl = url; updateDigest = sha
                } else { updateLabel = null; updateUrl = null; updateDigest = null }
            } else {
                val (tag, url, digest) = latestUpstream()
                val newer = st.versionName != null && compareDotted(tag, st.versionName) > 0
                if (newer && url != null) {
                    updateLabel = "MicroG RE officiel $tag disponible"
                    updateUrl = url; updateDigest = digest
                } else { updateLabel = null; updateUrl = null; updateDigest = null }
            }
            val now = System.currentTimeMillis()
            context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                .putLong("last_microg_update_check", now).apply()
            lastCheck = now
            if (manual && updateLabel == null) message = null // déjà affiché dans la section Mises à jour MicroG, pas de doublon
        }.onFailure { if (manual) message = "Vérification impossible : ${it.message}" }
    }

    var autoWeekly by remember {
        mutableStateOf(context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getBoolean("microg_auto_weekly", false))
    }
    // Weekly automatic detection starts after the first tap on the small
    // top button; afterwards, if a week passes, opening this tab checks
    // automatically even if the button is forgotten.
    LaunchedEffect(Unit) {
        if (autoWeekly && System.currentTimeMillis() - lastCheck >= WEEK_MS) checkMicroGUpdate(manual = false)
    }
    fun checkNowAndEnableWeekly() {
        if (busy) return
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
            .putBoolean("microg_auto_weekly", true).apply()
        autoWeekly = true
        busy = true; message = null
        scope.launch { checkMicroGUpdate(manual = true); busy = false }
    }

    fun refresh() {
        status = readStatus(context); oldStatus = readStatus(context, OLD_MICROG_PKG); potStatus = readStatus(context, POT_HELPER_PKG); officialManagerStatus = readStatus(context, OFFICIAL_MANAGER_PKG); latestApk = latestDownloadedApk(context)
        // A download banner is transient: once back on this page (installer
        // shown / download finished), it must not stay stuck at the top.
        if (!busy && (message?.startsWith("Téléchargement PotHelper officiel") == true || message?.startsWith("Téléchargement de la mise à jour MicroG") == true || message?.startsWith("Téléchargement de MicroG RE Lite") == true)) message = null
    }
    val lifecycleOwner = context as? ComponentActivity
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) refresh()
        }
        lifecycleOwner?.lifecycle?.addObserver(observer)
        onDispose { lifecycleOwner?.lifecycle?.removeObserver(observer) }
    }
    fun openSettings() {
        if (!openMicroGSettings(context)) {
            message = "MicroG RE n'est pas encore installé : installe MicroG RE Lite ci-dessous, puis reviens ici."
        }
    }
    fun openDestination(vararg destinationNames: String) {
        if (!openMicroGDestination(context, *destinationNames)) {
            message = "Écran MicroG introuvable dans la version installée : ouvre les paramètres MicroG, ou installe/mets à jour MicroG RE ci-dessus."
        }
    }

    if (showAbout) {
        AlertDialog(
            onDismissRequest = { showAbout = false },
            title = { Text("À propos de MicroG RE") },
            text = {
                Text(
                    "Version installée : ${status.versionName ?: "non installé"}\n" +
                        "Variante : ${when { status.official -> "MicroG RE officiel reconnu"; status.lite -> "MicroG RE Lite reconnu (signature Lucas)"; status.installed -> "signature inconnue"; else -> "non installé" }}\n" +
                        "" +
                        "Package : $MICROG_PKG\n" +
                        "Patchs preview : sélectionnables dans Sources"
                )
            },
            confirmButton = {
                TextButton(onClick = { showAbout = false }) { Text("Fermer") }
            }
        )
    }

    PinnedHeaderPage(
        header = { PageHeader(title = "MicroG RE", subtitle = "Paramètres MicroG") },
        scrollState = scrollState,
        modifier = modifier,
        onHeaderHeightChange = onHeaderHeightChange
    ) { insets ->
        SettingsColumn(
            modifier = Modifier
                .fillMaxSize()
                .verticalScrollFade(scrollState)
                .verticalScroll(scrollState)
                .padding(
                    start = insets.horizontal,
                    top = insets.top + Defaults.SpaceMedium,
                    end = insets.horizontal,
                    bottom = bottomBarHeight + Defaults.SpaceLarge
                )
        ) {
            // Carte statut, dans le graphique Morphe (dégradé comme les cartes d'applications)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(Defaults.CornerExtraLarge))
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFF123B5C), Color(0xFF0E5A5A), Color(0xFF1B7A6E))
                        )
                    )
                    .padding(Defaults.SpaceLarge)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            MaterialSymbols.Rounded.Cloud,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(34.dp)
                        )
                        Spacer(Modifier.width(Defaults.SpaceMedium))
                        Column {
                            Text(
                                when {
                                    status.official -> "MicroG RE officiel reconnu"
                                    status.lite -> "MicroG RE Lite reconnu"
                                    status.installed -> "MicroG installé, signature inconnue"
                                    else -> "MicroG RE à installer"
                                },
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                when {
                                    status.official -> "Installé : ${status.versionName ?: "?"}"
                                    status.lite -> "Installé : ${status.versionName ?: "?"} (signature Lucas)"
                                    status.installed -> "Installé, mais signature ni officielle ni Lite : ${status.versionName ?: "?"}"
                                    else -> "Non installé : YouTube et YouTube Music patchés exigent MicroG d'abord"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                    }
                    if (status.lite) {
                        Text(
                            "YouTube patché peut afficher « Le MicroG installé n’est pas recommandé par Morphe » : c’est normal avec MicroG RE Lite, appuie sur « Ignorer » et ne désinstalle pas MicroG.",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.8f)
                        )
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall), verticalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall)) {
                        OutlinedButton(
                            enabled = !busy && status.recognized,
                            onClick = { checkNowAndEnableWeekly() },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Icon(MaterialSymbols.Rounded.Sync, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Vérifier les mises à jour", style = MaterialTheme.typography.labelMedium)
                        }
                        OutlinedButton(
                            onClick = { showAddonInfo = !showAddonInfo },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Icon(MaterialSymbols.Rounded.Extension, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Informations de l'add-on", style = MaterialTheme.typography.labelMedium)
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                if (showAddonInfo) MaterialSymbols.Rounded.Expand_less else MaterialSymbols.Rounded.Expand_more,
                                contentDescription = if (showAddonInfo) "Fermer les informations de l'add-on" else "Ouvrir les informations de l'add-on",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                        if (!status.installed) Button(
                            enabled = !busy,
                            onClick = {
                                busy = true; message = "Téléchargement de MicroG RE Lite depuis le GitHub de Lucas, empreinte SHA-256 vérifiée…"
                                scope.launch {
                                    runCatching {
                                        val file = downloadLite(context)
                                        message = null
                                        installApkFile(context, file)
                                    }.onFailure { message = "Installation de MicroG RE Lite impossible : ${it.message}" }
                                    busy = false; refresh()
                                }
                            }
                        ) {
                            Text("Installer MicroG RE Lite")
                        }
                    }
                    if (busy) LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                }
            }

            // Tiroir add-on : fermé par défaut, ouvert par le bouton puzzle à droite de « Vérifier les mises à jour ».
            AnimatedVisibility(visible = showAddonInfo) {
            SurfaceCard {
                Column(
                    modifier = Modifier.padding(Defaults.SpaceLarge),
                    verticalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (status.lite) Color(0xFF1B7A6E) else MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(
                                text = when {
                                    status.lite -> "Add-on MicroG RE Lite détecté"
                                    status.official -> "MicroG RE officiel détecté (pas Lite)"
                                    status.installed -> "MicroG détecté, signature inconnue"
                                    else -> "Add-on MicroG RE Lite non installé"
                                },
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = if (status.lite) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Text(
                        text = "Application complémentaire : MicroG RE Lite (paquet app.morphe.android.gms) · détection réelle : " + when {
                            status.lite -> "installée et reconnue, version ${status.versionName ?: "?"}."
                            status.official -> "non installée, c'est le MicroG RE officiel qui est présent, version ${status.versionName ?: "?"}."
                            status.installed -> "présente mais signature inconnue, version ${status.versionName ?: "?"}."
                            else -> "non installée sur ce téléphone."
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Compatibilité binaire : " +
                            if (Build.SUPPORTED_ABIS.contains("arm64-v8a"))
                                "arm64-v8a détectée, compatible avec Morphe Manager Extended et MicroG RE Lite."
                            else
                                "architecture ${Build.SUPPORTED_ABIS.firstOrNull() ?: "inconnue"}, arm64-v8a non détectée, compatibilité à vérifier avant patchage.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Système : Android ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT}) · architecture ${Build.SUPPORTED_ABIS.firstOrNull() ?: "inconnue"}" +
                            if (Build.SUPPORTED_ABIS.firstOrNull() == "arm64-v8a") " : optimisée pour mon architecture" else "",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Compatibilité Morphe / patchs : " + when {
                            status.official -> "MicroG RE officiel reconnu, compatible avec les patchs YouTube / YouTube Music."
                            status.lite -> "MicroG RE Lite reconnue (signature Lucas), application complémentaire liée à Morphe Manager Extended ; si YouTube patché affiche « Le MicroG installé n’est pas recommandé par Morphe », c’est normal avec Lite : appuie sur « Ignorer », ne désinstalle pas MicroG."
                            status.installed -> "signature ni officielle ni Lite, les patchs YouTube risquent de la rejeter."
                            else -> "aucun MicroG installé, installe MicroG RE Lite ci-dessus avant de patcher YouTube / YouTube Music."
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = if (status.addonRole != null)
                            "Déclaration add-on intégrée à l'APK : ${status.addonRole} (meta-data lue dans MicroG RE Lite)."
                        else
                            "Déclaration add-on intégrée à l'APK : pas encore dans cette version de MicroG RE Lite, elle arrive avec sa prochaine mise à jour.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            }

            message?.let {
                SurfaceCard {
                    Text(it, modifier = Modifier.padding(Defaults.SpaceLarge), style = MaterialTheme.typography.bodyMedium)
                }
            }

            // Extended 2.8.5 : migration sûre depuis les versions officielles.
            // Android décide selon le paquet et la signature, pas selon le nom :
            // Morphe Manager Extended a un paquet différent de l’officiel, donc
            // les deux coexistent sans se remplacer ; MicroG RE Lite a le même
            // paquet que le MicroG RE officiel mais une signature différente,
            // donc Android interdit l’installation par-dessus.
            SurfaceCard {
                Column(
                    modifier = Modifier.padding(Defaults.SpaceLarge),
                    verticalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall)
                ) {
                    Text(
                        "Migration depuis les versions officielles",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (officialManagerStatus.installed)
                            "Morphe Manager officiel détecté (${officialManagerStatus.versionName ?: "version inconnue"}) : Morphe Manager Extended s’installe à côté, sans le remplacer et sans effacer sa configuration, parce que les deux applications n’ont pas le même paquet. La configuration de l’officiel reste dans l’officiel : exporte-la ou note-la depuis l’officiel avant de le désinstaller, puis réapplique tes réglages ici. Les mises à jour de Morphe Manager Extended, elles, s’installent bien par-dessus Morphe Manager Extended, sans désinstaller."
                        else
                            "Morphe Manager officiel non détecté : Morphe Manager Extended s’installe à côté de l’officiel sans le remplacer, parce que les deux applications n’ont pas le même paquet, et ses propres mises à jour s’installent par-dessus lui-même sans désinstaller ni perdre sa configuration.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        when {
                            status.official ->
                                "MicroG RE officiel détecté : MicroG RE Lite a le même paquet mais une signature différente, donc Android interdit de l’installer par-dessus. Pour passer à Lite, il faut d’abord désinstaller le MicroG RE officiel, ce qui efface ses comptes et ses réglages, puis installer MicroG RE Lite et te reconnecter à ton compte YouTube classique. Aucune application ne peut contourner cette règle d’Android."
                            status.lite ->
                                "MicroG RE Lite détectée : ses mises à jour s’installent bien par-dessus MicroG RE Lite, sans désinstaller et sans perdre les comptes. En revanche, le MicroG RE officiel ne peut pas s’installer par-dessus Lite, parce que la signature est différente : ce serait désinstallation, perte des comptes, puis reconnexion."
                            status.installed ->
                                "MicroG détecté avec une signature inconnue : ni Lite ni l’officiel ne peuvent s’installer par-dessus si la signature diffère. Désinstaller peut effacer les comptes MicroG, puis il faudra te reconnecter."
                            else ->
                                "Aucun MicroG détecté : MicroG RE Lite peut s’installer directement, puis ses mises à jour s’installeront par-dessus elle-même sans désinstaller."
                        },
                        style = MaterialTheme.typography.bodyMedium
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall),
                        verticalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall)
                    ) {
                        if (officialManagerStatus.installed) {
                            OutlinedButton(onClick = {
                                val launch = context.packageManager.getLaunchIntentForPackage(OFFICIAL_MANAGER_PKG)
                                if (launch != null) {
                                    context.startActivity(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                                } else {
                                    message = "Morphe Manager officiel est détecté, mais Android ne propose pas de bouton pour l’ouvrir depuis ici : ouvre-le depuis ton écran d’accueil pour exporter ou noter ta configuration."
                                }
                            }) {
                                Text("Ouvrir Morphe Manager officiel")
                            }
                        }
                        OutlinedButton(onClick = {
                            val json = optimalConfigJson(context)
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("morphe-manager-extended-config", json))
                            message = "Configuration de Morphe Manager Extended copiée : colle-la dans un fichier ou une note pour la sauvegarder avant toute désinstallation, puis réimporte-la avec « Importer la configuration » plus bas."
                        }) {
                            Text("Sauvegarder ma configuration Extended")
                        }
                    }
                }
            }

            if (oldStatus.installed) {
                SurfaceCard {
                    Text(
                        "Ancien MicroG encore présent : ${oldStatus.versionName ?: "?"} ($OLD_MICROG_PKG). " +
                            "Ne le désinstalle pas avant la copie de tes comptes vers le nouveau MicroG.",
                        modifier = Modifier.padding(Defaults.SpaceLarge),
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }

            if (!status.installed || (status.installed && !status.recognized)) {
                SurfaceCard {
                    Column(modifier = Modifier.padding(Defaults.SpaceLarge), verticalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall)) {
                        Text(
                            if (!status.installed)
                                "Installe MicroG RE Lite ci-dessus avant YouTube / YouTube Music patchés. C’est le projet de Lucas, lié à son GitHub. Si YouTube patché affiche « Le MicroG installé n’est pas recommandé par Morphe », c’est normal avec Lite : appuie sur « Ignorer » et ne désinstalle pas MicroG. Le MicroG RE officiel (Morphe MicroG) reste disponible en secours dans les paramètres avancés en bas de cet écran."
                            else
"Signature ni officielle ni Lite : YouTube patché risque de le rejeter. Désinstaller peut effacer les comptes MicroG.",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }

            if (!status.recognized && status.installed || (status.official && status.versionCode < EMBEDDED_VERSION_CODE)) {
                SurfaceCard {
                    Column(modifier = Modifier.padding(Defaults.SpaceLarge), verticalArrangement = Arrangement.spacedBy(Defaults.SpaceSmall)) {
                        Text("Retour arrière / version de secours", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Ancienne version ou signature non reconnue détectée. En secours seulement, tu peux installer le MicroG RE officiel (Morphe MicroG) embarqué, sans chercher dans les paramètres. Ce n'est pas l'installation par défaut, qui est MicroG RE Lite. Attention : changer de signature peut effacer les comptes MicroG, il faudra te reconnecter à ton compte YouTube classique une fois l'application YouTube ouverte.", style = MaterialTheme.typography.bodyMedium)
                        Button(enabled = !busy, onClick = {
                            busy = true; message = null
                            scope.launch {
                                runCatching { installApkFile(context, extractEmbedded(context)) }
                                    .onFailure { message = "Retour arrière impossible : ${it.message}" }
                                busy = false; refresh()
                            }
                        }) { Text("MicroG RE officiel (Morphe MicroG) $EMBEDDED_VERSION") }
                    }
                }
            }

            SettingsSection(title = "Mises à jour MicroG", icon = MaterialSymbols.Rounded.Cloud_download) {
                SettingsGroup {
                    InfoRow(
                        MaterialSymbols.Rounded.Schedule,
                        updateLabel ?: "MicroG est à jour",
                        (if (autoWeekly) "Vérification automatique chaque semaine" else "Appuie sur « Vérifier les mises à jour » en haut pour activer la vérification automatique chaque semaine") +
                            (if (lastCheck > 0L) " · dernière : " + java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.FRANCE).format(java.util.Date(lastCheck)) else "")
                    )
                    if (updateUrl != null) {
                        SettingsItem(
                            onClick = {
                                if (busy) return@SettingsItem
                                busy = true; message = "Téléchargement de la mise à jour MicroG…"
                                scope.launch {
                                    runCatching {
                                        val file = downloadTo(context, updateUrl!!, "microg-update.apk", updateDigest)
                                        message = null
                                        installApkFile(context, file)
                                    }.onFailure { message = "Téléchargement impossible : ${it.message}" }
                                    busy = false; refresh()
                                }
                            },
                            icon = MaterialSymbols.Rounded.Cloud_download,
                            title = "Installer la mise à jour",
                            subtitle = updateLabel ?: ""
                        )
                    }
                }
            }

            SettingsSection(title = "PoToken (PotHelper)", icon = MaterialSymbols.Rounded.Key) {
                SettingsGroup {
                    InfoRow(
                        MaterialSymbols.Rounded.Info,
                        if (potStatus.installed) "PotHelper installé : ${potStatus.versionName ?: "?"}" else "PotHelper non installé",
                        "Application officielle Morphe, à côté de MicroG. Utile si une application patchée demande encore un PoToken."
                    )
                    SettingsItem(
                        onClick = {
                            if (busy) return@SettingsItem
                            busy = true; message = null
                            scope.launch {
                                runCatching {
                                    val (tag, url, digest) = latestPotHelper()
                                    if (url == null) message = "Aucune version PotHelper trouvée en amont."
                                    else {
                                        message = "Téléchargement PotHelper officiel $tag…"
                                        val file = downloadTo(context, url, "pot-helper-$tag.apk", digest)
                                        message = null
                                        installApkFile(context, file)
                                    }
                                }.onFailure { message = "Téléchargement PotHelper impossible : ${it.message}" }
                                busy = false; refresh()
                            }
                        },
                        icon = MaterialSymbols.Rounded.Install_mobile,
                        title = if (potStatus.installed) "Mettre à jour / réinstaller PotHelper" else "Installer PotHelper (PoToken)",
                        subtitle = "Depuis la source officielle MorpheApp/PotHelper, empreinte SHA-256 vérifiée"
                    )
                    if (potStatus.installed) {
                        SettingsItem(
                            onClick = {
                                val launch = context.packageManager.getLaunchIntentForPackage(POT_HELPER_PKG)
                                    ?: Intent().setComponent(ComponentName(POT_HELPER_PKG, "$POT_HELPER_PKG.MainActivity"))
                                runCatching { context.startActivity(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
                                    .onFailure { message = "PotHelper installé, mais son écran ne s'ouvre pas : c'est un service, aucune action n'est nécessaire." }
                            },
                            icon = MaterialSymbols.Rounded.Open_in_new.autoMirrored,
                            title = "Ouvrir PotHelper",
                            subtitle = "Application séparée, utilisée à côté de MicroG"
                        )
                    }
                    SettingsItem(
                        onClick = {
                            runCatching {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/MorpheApp/PotHelper")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                            }.onFailure { message = "Page PotHelper introuvable." }
                        },
                        icon = MaterialSymbols.Rounded.Code,
                        title = "Source officielle PotHelper",
                        subtitle = "github.com/MorpheApp/PotHelper"
                    )
                }
            }

            SettingsSection(title = "Paramètres MicroG", icon = MaterialSymbols.Rounded.Settings) {
                SettingsGroup {
                    MicroGRow(MaterialSymbols.Rounded.Person, "Compte", "Comptes Google connectés à MicroG") { openDestination("accountManagerFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Notifications, "Cloud messaging", "Notifications push des applications") { openDestination("gcmFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Security, "Confidentialité", "Authentification et applications") { openDestination("privacyFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Verified, "Device Attestation", "Attestation de l'appareil") { openDestination("safetyNetFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Storefront, "Services du Play Store", "Services Google Play") { openDestination("vendingFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Person, "Profil professionnel", "Compte professionnel") { openDestination("workProfileFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Push_pin, "Localisation", "Services de localisation") { openDestination("nav_location", "locationPreferencesFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Checklist, "Auto-Vérification", "Vérifier la configuration microG") { openDestination("selfcheckFragment") }
                    MicroGRow(MaterialSymbols.Rounded.Code, "GitHub", "Dépôt du code source MicroG RE") { openMicroGGithub(context) }
                    MicroGRow(MaterialSymbols.Rounded.Tune, "Paramètres de l'application", "Langue, apparence, icône et mises à jour") { openDestination("appSettingsFragment") }
                    MicroGRow(
                        MaterialSymbols.Rounded.Info,
                        "À propos de MicroG RE",
                        if (status.installed) "Version ${status.versionName ?: "?"}" else "MicroG RE Lite à installer (officiel $EMBEDDED_VERSION en secours avancé)"
                    ) { showAbout = true }
                }
            }

            SettingsSection(title = "Première installation et configuration", icon = MaterialSymbols.Rounded.Auto_awesome) {
                SettingsGroup {
                    InfoRow(
                        MaterialSymbols.Rounded.Download,
                        latestApk?.let { "Dernière APK téléchargée détectée : ${it.label} ${it.version ?: ""}".trim() }
                            ?: "Aucune APK récente détectée dans Téléchargements",
                        latestApk?.file?.name ?: "Après un téléchargement automatique en arrière-plan, le fichier est repris automatiquement pour le patch. Une APK déjà dans Téléchargements à la version recommandée est réutilisée sans retélécharger."
                    )
                    if (latestApk != null) {
                        SettingsItem(
                            onClick = { installApkFile(context, latestApk!!.file) },
                            icon = MaterialSymbols.Rounded.Install_mobile,
                            title = "Installer la dernière APK détectée",
                            subtitle = "Android demandera toujours ta confirmation : aucune installation silencieuse."
                        )
                    }
                    SettingsItem(
                        onClick = {
                            if (busy) return@SettingsItem
                            busy = true; message = null
                            scope.launch {
                                runCatching {
                                    // Preconfiguration optimale + initialisation
                                    applyConfigJson(context, optimalConfigJson(context))
                                    context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit()
                                        .putBoolean("microg_auto_weekly", true).apply()
                                    autoWeekly = true
                                    managerPrefs.useExpertMode.update(false)
                                    managerPrefs.useManagerPrereleases.update(false)
                                    // Optimisation automatique simple, rapide, stable, debutant
                                    managerPrefs.stripUnusedNativeLibs.update(true)
                                    managerPrefs.extendedBoostInstallRam.update(true)
                                    when {
                                        !context.packageManager.canRequestPackageInstalls() -> {
                                            message = "Étape 1 : autorise l'installation depuis Morphe Manager Extended, puis reviens appuyer sur « Tout préparer »."
                                            context.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:${context.packageName}")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                                        }
                                        !readStatus(context).installed -> {
                                            message = "Étape 2 : téléchargement de MicroG RE Lite depuis le GitHub de Lucas, empreinte SHA-256 vérifiée…"
                                            val file = downloadLite(context)
                                            message = "Étape 2 : installe MicroG RE Lite, puis reviens appuyer sur « Tout préparer »."
                                            installApkFile(context, file)
                                        }
                                        !readStatus(context, POT_HELPER_PKG).installed -> {
                                            message = "Étape 3 : téléchargement PotHelper officiel…"
                                            val (tag, url, digest) = latestPotHelper()
                                            if (url != null) {
                                                val file = downloadTo(context, url, "pot-helper-$tag.apk", digest)
                                                message = "Étape 3 : installe PotHelper, puis reviens ici."
                                                installApkFile(context, file)
                                            } else message = "PotHelper introuvable en amont, le reste est prêt."
                                        }
                                        else -> {
                                            checkMicroGUpdate(manual = false)
                                            message = "Tout est prêt : MicroG reconnu, PotHelper présent, mises à jour hebdomadaires actives, version recommandée sélectionnée automatiquement et téléchargement en arrière-plan. Choisis YouTube dans Applications pour patcher."
                                        }
                                    }
                                }.onFailure { message = "Préparation impossible : ${it.message}" }
                                busy = false; refresh()
                            }
                        },
                        icon = MaterialSymbols.Rounded.Auto_awesome,
                        title = "Tout préparer automatiquement",
                        subtitle = "Première installation guidée étape par étape, mises à jour hebdomadaires, préconfiguration optimale"
                    )
                    SettingsItem(
                        onClick = {
                            val json = optimalConfigJson(context)
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            clipboard.setPrimaryClip(ClipData.newPlainText("morphe-manager-extended-config", json))
                            message = "Configuration JSON copiée : colle-la où tu veux pour la sauvegarder ou la partager."
                        },
                        icon = MaterialSymbols.Rounded.Content_copy,
                        title = "Exporter la configuration (JSON texte)",
                        subtitle = "Copie la préconfiguration optimale dans le presse-papiers"
                    )
                    SettingsItem(
                        onClick = {
                            val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                            val text = clipboard.primaryClip?.getItemAt(0)?.coerceToText(context)?.toString().orEmpty()
                            if (applyConfigJson(context, text)) {
                                autoWeekly = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                                    .getBoolean("microg_auto_weekly", true)
                                scope.launch {
                                    managerPrefs.useExpertMode.update(false)
                                    managerPrefs.useManagerPrereleases.update(false)
                                    managerPrefs.stripUnusedNativeLibs.update(true)
                                    managerPrefs.extendedBoostInstallRam.update(true)
                                }
                                message = "Configuration importée et appliquée : OK. Il faudra te reconnecter à ton compte YouTube classique une fois l'application YouTube ouverte."
                                refresh()
                            } else {
                                message = "Presse-papiers sans configuration valide : copie d'abord un JSON exporté, puis réessaie."
                            }
                        },
                        icon = MaterialSymbols.Rounded.Download,
                        title = "Importer la configuration (JSON texte)",
                        subtitle = "Colle un JSON exporté, puis appuie ici : paramètres injectés et appliqués"
                    )
                }
            }

            SettingsItem(
                onClick = { showAdvanced = !showAdvanced },
                icon = MaterialSymbols.Rounded.Tune,
                title = if (showAdvanced) "Masquer les paramètres avancés" else "Paramètres avancés (masqués)",
                subtitle = "Shizuku et installateur : seulement si tu en as besoin, pas mis en avant"
            )
            if (showAdvanced) SettingsSection(title = "Intégration système", icon = MaterialSymbols.Rounded.Tune) {
                SettingsGroup {
                    MicroGRow(MaterialSymbols.Rounded.Security, "Shizuku : autoriser l'accès", "Autorisation seulement : installation APK classique pour l\u0027instant ; appuie pour ouvrir Shizuku et autoriser Morphe Manager Extended") {
                        val launch = context.packageManager.getLaunchIntentForPackage("moe.shizuku.privileged.api")
                        if (launch != null) context.startActivity(launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                        else message = "Shizuku n'est pas installé : installe Shizuku/Shizuku+, démarre-le, puis reviens autoriser Morphe Manager Extended."
                    }
                    MicroGRow(MaterialSymbols.Rounded.Install_mobile, "Installateur d'applications", "Gérer quel installateur Android utilise pour les APK Morphe Manager Extended/MicroG") {
                        runCatching {
                            context.startActivity(Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:${context.packageName}")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
                        }.onFailure { message = "Réglage installateur introuvable sur ce système." }
                    }
                    InfoRow(
                        MaterialSymbols.Rounded.Check_circle,
                        "État des autorisations",
                        "Installation APK : ${if (context.packageManager.canRequestPackageInstalls()) "autorisée" else "à autoriser"} · Shizuku : autorisation dans Shizuku"
                    )
                    SettingsItem(
                        onClick = {
                            if (busy) return@SettingsItem
                            busy = true; message = null
                            scope.launch {
                                runCatching { installApkFile(context, extractEmbedded(context)) }
                                    .onFailure { message = "Installation du secours officiel impossible : ${it.message}" }
                                busy = false; refresh()
                            }
                        },
                        icon = MaterialSymbols.Rounded.Install_mobile,
                        title = "MicroG RE officiel (Morphe MicroG)",
                        subtitle = "Secours uniquement, version embarquée $EMBEDDED_VERSION : ce n'est pas l'installation par défaut (MicroG RE Lite). Changer de signature peut effacer les comptes MicroG."
                    )
                }
            }

        }
        ListScrollbar(
            scrollState = scrollState,
            modifier = Modifier.padding(insets.scrollbarPadding(bottom = bottomBarHeight))
        )
        ScrollToTopButton(scrollState = scrollState, extraBottomPadding = bottomBarHeight)
    }
}

@Composable
private fun MicroGRow(icon: ImageVector, title: String, subtitle: String, onClick: () -> Unit) {
    SettingsItem(onClick = onClick, icon = icon, title = title, subtitle = subtitle)
}

/** Information seulement : non cliquable, aucune flèche. */
@Composable
private fun InfoRow(icon: ImageVector, title: String, subtitle: String) {
    SurfaceCard {
        IconTextRow(
            modifier = Modifier.padding(Defaults.SpaceLarge),
            leadingContent = { ThemedIcon(icon = icon) },
            title = title,
            description = subtitle
        )
    }
}


