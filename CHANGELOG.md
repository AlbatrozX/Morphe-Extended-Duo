# Français

## Morphe Manager Extended 2.8.6 — un seul écran de téléchargement

- Les deux écrans de téléchargement qui se suivaient sont combinés en un seul : un seul encadré bleu réunit l’information et le petit tutoriel, et un seul appui sur « Télécharger l’APK » ouvre directement la fenêtre internet séparée, à côté de l’application, en mode WebView.
- Dans cette fenêtre, on descend soi-même jusqu’au bouton « Télécharger » de la page et on appuie dessus manuellement, puis le fichier est repris automatiquement pour continuer le patch. Le petit bandeau discret « Retour sur Morphe Manager Extended » est toujours là.
- Les boutons « Choisir le fichier moi-même » et « Annuler » restent présents, ainsi que l’avertissement « source inconnue », qui est normal hors Play Store.
- Le reste n’a pas été touché : version recommandée sélectionnée automatiquement, sans menu de choix de version, mode simple par défaut, MicroG RE Lite par défaut. MicroG RE Lite n’est pas modifiée par cette version.

SHA-256 : `faa71c95639a7e1f7f7b3c4d1512b35ee8c3919342581540357d0a28477b39e0`

Préparé avec l'aide d'une IA et testé par moi-même.

## Morphe Manager Extended 2.8.5 — fenêtre de téléchargement propre, mode simple par défaut

- La fenêtre internet séparée de téléchargement est corrigée : plus de grand bandeau noir cassé en haut ni de page coincée derrière la barre d’état. Elle affiche seulement un petit bandeau discret « Retour sur Morphe Manager Extended », propre et sous la barre d’état, sans gros bouton.
- Fermer cette fenêtre, ou revenir en arrière quand la page ne peut plus reculer, ramène proprement à l’étape de téléchargement : le parcours de patchage et l’application restent ouverts, et on peut rouvrir la page quand on veut. Quand le téléchargement est lancé depuis la page, le fichier continue d’être repris automatiquement pour continuer le patch.
- Le mode expert est désactivé par défaut : les nouvelles installations démarrent en mode simple, avec la version recommandée sélectionnée automatiquement et la présélection recommandée des patchs. Un ancien état hérité en mode expert repasse en mode simple une seule fois ; ensuite, si l’utilisateur active lui-même le mode expert dans les paramètres, son choix explicite est conservé et n’est plus écrasé.
- L’avertissement de YouTube patché est expliqué clairement dans l’application : si YouTube affiche « Le MicroG installé n’est pas recommandé par Morphe », c’est normal avec MicroG RE Lite, parce que les patchs Morphe officiels attendent le certificat du MicroG RE officiel alors que MicroG RE Lite est signée par Lucas. Il faut appuyer sur « Ignorer » et ne pas désinstaller MicroG. Aucun contournement de signature n’est intégré.
- Aide à la migration depuis les versions officielles, dans l’onglet MicroG RE : Morphe Manager Extended s’installe à côté du Morphe Manager officiel sans le remplacer ni effacer sa configuration, parce que les paquets sont différents, et ses propres mises à jour s’installent par-dessus lui-même. MicroG RE Lite, elle, a le même paquet que le MicroG RE officiel mais une signature différente : Android interdit donc l’installation par-dessus, et passer de l’un à l’autre demande une désinstallation, avec perte des comptes MicroG puis reconnexion. L’application détecte les versions officielles, explique la marche à suivre et permet de sauvegarder la configuration Extended avant toute désinstallation.
- MicroG RE Lite n’est pas modifiée par cette version.

SHA-256 : `8630a18d40e61c201c7e5bc7b233766a8162e768204a121a6483dd8247f85268`

Préparé avec l'aide d'une IA et testé par moi-même.


## Morphe Manager Extended 2.8.4 — téléchargement manuel en fenêtre séparée

- Le parcours de téléchargement redevient simple et manuel, comme dans l’application d’origine : après le clic sur « Télécharger », au moment de chercher l’APK, une fenêtre affiche un petit tutoriel qui explique où cliquer, puis le bouton « Télécharger l’APK » en bas ouvre le lien d’origine dans une fenêtre internet séparée, à côté de l’application, en mode WebView Android à la place du navigateur.
- La page ne s’ouvre plus intégrée dans le dialogue et elle n’atterrit plus directement sur la page après le bouton « Télécharger » : on descend soi-même jusqu’au bouton « Télécharger » de la page et on appuie dessus manuellement, puis le fichier est repris automatiquement pour continuer le patch.
- Le reste n’a pas été touché : version recommandée sélectionnée automatiquement, sans menu de choix de version, réutilisation directe de l’APK déjà présente dans Téléchargements, MicroG RE Lite par défaut et bouton PotHelper officiel.
- Grand coup de refresh des deux projets : vitrine, sitemap et robots corrigés, licence GPL-3.0 et notice Morphe ajoutées, descriptions et sujets GitHub à jour, journaux des modifications complétés, notes de version réécrites en français avec les accents et les apostrophes, empreintes SHA-256 corrigées.
- MicroG RE Lite n’est pas modifiée dans son code par cette version ; sa documentation et sa vitrine ont été mises à jour en 8.6.

SHA-256 : `4226e38a2bb24e0469786357d4810d7e184c97198ef7c2e2b8e08af724dfe4d4`

Préparé avec l'aide d'une IA et testé par moi-même.

# English

## Morphe Manager Extended 2.8.6 — a single download screen

- The two download screens that followed one another are combined into one: a single blue box holds both the information and the small tutorial, and a single tap on “Télécharger l’APK” opens the separate internet window directly, beside the application, in WebView mode.
- In that window, you scroll down yourself to the page’s “Télécharger” button and tap it manually, then the file is resumed automatically to continue patching. The small, discreet “Retour sur Morphe Manager Extended” banner is still there.
- The “Choisir le fichier moi-même” and “Annuler” buttons are still there, as is the “source inconnue” warning, which is normal outside the Play Store.
- Nothing else was touched: recommended version selected automatically, no version-choice menu, simple mode by default, MicroG RE Lite by default. MicroG RE Lite is not changed by this version.

SHA-256: `faa71c95639a7e1f7f7b3c4d1512b35ee8c3919342581540357d0a28477b39e0`

Prepared with the help of an AI and tested by myself.

## Morphe Manager Extended 2.8.5 — clean download window, simple mode by default

- The separate internet download window is fixed: no more big broken black banner at the top and no page stuck behind the status bar. It only shows a small, discreet “Retour sur Morphe Manager Extended” banner, clean and below the status bar, with no big button.
- Closing this window, or going back when the page cannot go back any further, returns cleanly to the download step: the patching flow and the application stay open, and the page can be reopened whenever needed. When the download is started from the page, the file is still resumed automatically to continue patching.
- Expert mode is off by default: new installations start in simple mode, with the recommended version selected automatically and the recommended patch preselection. An inherited expert-mode state is switched back to simple mode once; after that, if the user enables expert mode themselves in the settings, their explicit choice is kept and is no longer overwritten.
- The patched YouTube warning is explained clearly in the application: if YouTube shows “Le MicroG installé n’est pas recommandé par Morphe”, that is normal with MicroG RE Lite, because the official Morphe patches expect the official MicroG RE certificate while MicroG RE Lite is signed by Lucas. Tap “Ignorer” and do not uninstall MicroG. No signature bypass is included.
- Migration help from the official versions, in the MicroG RE tab: Morphe Manager Extended installs beside the official Morphe Manager without replacing it or erasing its configuration, because the packages are different, and its own updates install over itself. MicroG RE Lite, however, has the same package as the official MicroG RE but a different signature: Android therefore forbids installing over it, and switching from one to the other requires uninstalling, with loss of the MicroG accounts and then signing in again. The application detects the official versions, explains the steps and lets you save the Extended configuration before any uninstall.
- MicroG RE Lite is not changed by this version.

SHA-256: `8630a18d40e61c201c7e5bc7b233766a8162e768204a121a6483dd8247f85268`

Prepared with the help of an AI and tested by myself.

## Morphe Manager Extended 2.8.4 — manual download in a separate window

- The download flow is simple and manual again, as in the original application: after tapping “Télécharger”, when it is time to find the APK, a window shows a small tutorial explaining where to tap, then the “Télécharger l’APK” button at the bottom opens the original link in a separate internet window, beside the application, using Android WebView instead of the browser.
- The page no longer opens embedded inside the dialog and no longer lands directly on the page after the “Download” button: you scroll down to the page’s own “Download” button and tap it manually, then the file is resumed automatically to continue patching.
- Everything else is untouched: recommended version selected automatically, no version-choice menu, direct reuse of an APK already in Downloads, MicroG RE Lite by default and the official PotHelper button.
- Big refresh of both projects: showcase, sitemap and robots fixed, GPL-3.0 licence and Morphe notice added, GitHub descriptions and topics updated, changelogs completed, release notes rewritten in French with accents and apostrophes, SHA-256 fingerprints fixed.
- MicroG RE Lite’s code is not changed by this version; its documentation and showcase were updated to 8.6.

SHA-256: `4226e38a2bb24e0469786357d4810d7e184c97198ef7c2e2b8e08af724dfe4d4`

Prepared with the help of an AI and tested by myself.

## Morphe Manager Extended 2.8.3 — page de téléchargement direct intégrée

- Quand le site bloque le téléchargement automatique, la WebView interne n'ouvre plus la page de variante pleine de publicités (TikTok et autres encarts qui déconnent). Elle ouvre directement, physiquement et visiblement, la page de téléchargement direct après le bouton « Télécharger » : c'est cette ouverture réelle que le site prend en compte (cookies, compte à rebours, validation de la page).
- Publicités et liens externes bloqués dans la page intégrée : impossible de sortir vers TikTok ou une autre application, les encarts publicitaires sont masqués et le vrai bouton de téléchargement est mis en évidence et amené sous les yeux.
- Dès que le site sert le fichier, il est capté avec les cookies de la page et repris automatiquement pour continuer le patch, sans navigateur externe et sans contrôle anti-robot contourné.
- MicroG RE Lite n'est pas touchée par cette version.

Préparé avec l'aide d'une IA et testé par moi-même.

# English

## Morphe Manager Extended 2.8.3 — embedded direct download page

- When the site blocks automatic downloading, the internal WebView no longer opens the variant page full of ads (TikTok and other broken ad slots). It opens directly, physically and visibly, the direct download page after the “Download” button: that real opening is what the site takes into account (cookies, countdown, page validation).
- Ads and external links are blocked inside the embedded page: no way out to TikTok or another app, ad slots are hidden and the real download button is highlighted and scrolled into view.
- As soon as the site serves the file, it is captured with the page cookies and automatically resumed for patching, with no external browser and no anti-bot control bypassed.
- MicroG RE Lite is not touched by this version.

Prepared with the help of an AI and tested by myself.

# Français

## Morphe Manager Extended 2.8.2 — annonce accueil, tiroir add-on, téléchargement direct

- Annonce de mise à jour restaurée en haut de l'écran d'accueil, comme à l'origine : « Mise à jour Morphe Manager Extended disponible », avec la version prête à installer affichée. La vérification se fait au lancement, même si les mises à jour automatiques sont désactivées.
- Texte « Cortex détecté » supprimé complètement de l'onglet MicroG RE.
- Informations de l'add-on dans un tiroir déroulant : bouton puzzle « Informations de l'add-on » à droite de « Vérifier les mises à jour », flèche bas pour ouvrir, flèche haut pour fermer. Le bloc affiche l'état réel de MicroG RE Lite, sa compatibilité et sa déclaration add-on intégrée à l'APK quand elle est présente.
- Icône de vérification des mises à jour changée : cercles/flèches de synchronisation façon Windows Update, plus de loupe.
- Menu « Choisir la version à patcher » supprimé toujours, y compris en mode expert et en file d'attente : on va directement à l'étape télécharger la version recommandée. Une copie déjà sauvegardée à la version recommandée est réutilisée directement dans tous les modes. Le choix expert des patchs reste disponible ailleurs.
- Téléchargement automatique renforcé quand le site bloque : en-têtes et cookies suivis d'une page à l'autre, liens de redirection et formulaires reconnus, variante arm64/version recommandée préférée. Si le site bloque quand même la récupération automatique, sa page s'ouvre intégrée dans Morphe Manager Extended : un seul appui sur son bouton de téléchargement, le fichier est capté et repris automatiquement pour continuer le patch, sans se perdre dans un navigateur externe. Aucun contrôle anti-robot n'est contourné.
- MicroG RE Lite 8.6 déclare son rôle d'application complémentaire dans son APK (meta-data `com.albatrozx.microg_re_lite.ROLE = companion-gms-service` + description Android). Morphe Manager Extended lit cette déclaration et l'affiche dans le tiroir add-on. C'est purement informatif : aucune permission, aucun comportement système modifié, invisibilité conservée.

Préparé avec l'aide d'une IA et testé par moi-même.

# English

## Morphe Manager Extended 2.8.2 — home announcement, add-on drawer, direct download

- Update announcement restored at the top of the home screen, as originally: “Morphe Manager Extended update available”, showing the version ready to install. The check runs at launch even if automatic updates are off.
- “Cortex detected” text removed completely from the MicroG RE tab.
- Add-on information in a dropdown drawer: puzzle button “Add-on information” to the right of “Check for updates”, down arrow to open, up arrow to close. The block shows the real MicroG RE Lite state, its compatibility and its built-in add-on declaration when present.
- Update-check icon changed to sync circles/arrows like Windows Update, no more magnifying glass.
- “Choose the version to patch” menu always removed, including expert mode and batch queue: straight to downloading the recommended version. A saved copy at the recommended version is reused directly in every mode. Expert patch selection remains available elsewhere.
- Automatic download hardened when the site blocks it: headers and cookies followed across pages, redirect links and forms recognised, arm64/recommended variant preferred. If the site still blocks automatic retrieval, its page opens embedded inside Morphe Manager Extended: one tap on its download button, the file is captured and automatically resumed for patching, without getting lost in an external browser. No anti-bot control is bypassed.
- MicroG RE Lite 8.6 declares its companion-app role inside its APK (meta-data `com.albatrozx.microg_re_lite.ROLE = companion-gms-service` plus Android description). Morphe Manager Extended reads this declaration and shows it in the add-on drawer. Purely informative: no permission, no system behaviour changed, invisibility preserved.

Prepared with the help of an AI and tested by myself.

---

# Français

## 2.8.1 — 26 décembre 2026

- Correctif : quand aucun MicroG n'est installé, l'installation par défaut est maintenant **MicroG RE Lite**, le projet de Lucas lié à son GitHub (AlbatrozX/MicroG-RE-Lite). Le bouton s'appelle « Installer MicroG RE Lite » et l'étape 2 de « Tout préparer automatiquement » télécharge aussi MicroG RE Lite depuis son flux public, avec empreinte SHA-256 vérifiée avant installation.
- Avant ce correctif, ces deux parcours installaient en silence le MicroG RE officiel embarqué (« Morphe MicroG »). Ce n'est plus le défaut : le MicroG RE officiel (Morphe MicroG) embarqué reste uniquement en secours clairement étiqueté, dans les paramètres avancés masqués et le retour arrière.
- Les deux variantes restent reconnues (MicroG RE Lite signée Lucas et MicroG RE officiel). Avertissement honnête inchangé : YouTube patché peut afficher un avertissement de signature avec Lite, c'est normal.
- Menu « Besoin d'aide pour trouver l'APK ? » supprimé : la version recommandée est sélectionnée automatiquement et se télécharge en un clic (« Télécharger la version recommandée »), sans menu d'aide inutile.
- Téléchargement de l'APK recommandée en arrière-plan : l'URL directe du bouton de téléchargement est récupérée dans la page, le fichier part en arrière-plan dans Téléchargements et est repris automatiquement pour continuer le patch. Aucune page de validation à cliquer ; si le site ne donne pas de lien direct récupérable, un message clair en une phrase propose de choisir le fichier soi-même, sans laisser personne perdu sur la page.
- Réutilisation locale : avant tout téléchargement, une APK du même package et de la même version recommandée déjà présente dans Téléchargements est utilisée directement, sans retélécharger.
- Reconnexion MicroG : après le patchage et l'installation de YouTube / YouTube Music, l'écran de réussite rappelle qu'il faudra se reconnecter au compte YouTube classique dans MicroG à l'ouverture de YouTube, dans tous les cas, même sans import de configuration JSON.
- « Optimiser pour mon architecture » coché par défaut dans les paramètres du patcher (bibliothèques natives et fractions d'APK inutiles retirées pour l'architecture de l'appareil), et « Boost installation / RAM » coché par défaut : heap du patcher augmenté (40 % de la RAM, plafond 4096 Mo, au lieu d'un tiers plafonné à 3072 Mo), cache HTTP 150 Mo au lieu de 100 Mo au prochain démarrage, caches internes un peu augmentés et tampon d'écriture de l'installateur de 256 Ko. Réglages réels et mesurables, décochables dans les paramètres.
- Optimisation automatique simple, rapide, stable et débutant par défaut, et mini drapeau add-on dans l'onglet MicroG RE : petit badge « Add-on MicroG RE Lite détecté » quand MicroG RE Lite signée Lucas est installée (sinon l'état réel est affiché), avec lignes de compatibilité lues sur le téléphone, architecture et version Android, compatibilité Morphe / patchs selon la variante MicroG détectée, et Cortex détecté ou non (org.cortex.terminal). Chaque indicateur lit l'état réel, rien n'est décoratif.
- MicroG RE Lite elle-même n'est pas modifiée par cette version.

Préparé avec l'aide d'une IA et testé par moi-même.

# English

## 2.8.1 — 26 December 2026

- Fix: when no MicroG is installed, the default install is now **MicroG RE Lite**, Lucas's project linked to his GitHub (AlbatrozX/MicroG-RE-Lite). The button reads "Installer MicroG RE Lite" and step 2 of "Tout préparer automatiquement" also downloads MicroG RE Lite from its public feed, with the SHA-256 fingerprint verified before install.
- Before this fix, both flows silently installed the embedded official MicroG RE ("Morphe MicroG"). That is no longer the default: the embedded official MicroG RE (Morphe MicroG) remains only as a clearly labelled fallback, in the hidden advanced settings and rollback.
- Both variants stay recognized (MicroG RE Lite signed by Lucas and official MicroG RE). Honest warning unchanged: patched YouTube may show a signature warning with Lite, that is normal.
- "Need help finding the APK?" menu removed: the recommended version is selected automatically and downloads in one click, with no useless help menu.
- Background download of the recommended APK: the direct URL of the download button is recovered from the page, the file downloads in the background into Downloads and is picked up automatically to continue patching. No validation page to click; if the site gives no recoverable direct link, one clear sentence offers picking the file manually, never leaving anyone lost on the page.
- Local reuse: before any download, an APK of the same package and the same recommended version already in Downloads is used directly, with no re-download.
- MicroG reconnection: after patching and installing YouTube / YouTube Music, the success screen reminds you to sign back in to your classic YouTube account in MicroG when opening YouTube, in all cases, even without a JSON config import.
- "Optimize for my architecture" checked by default in patcher settings (unused native libraries and APK splits removed for the device architecture), and "Boost installation / RAM" checked by default: larger patcher heap (40% of RAM, 4096 MB cap, instead of one third capped at 3072 MB), 150 MB HTTP cache instead of 100 MB on next start, slightly larger internal caches and a 256 KB installer write buffer. Real, measurable settings, uncheckable in settings.
- Simple, fast, stable beginner automatic optimization by default, and a mini add-on flag in the MicroG RE tab: a small "Add-on MicroG RE Lite détecté" badge when MicroG RE Lite signed by Lucas is installed (otherwise the real state is shown), with compatibility lines read from the phone, architecture and Android version, Morphe / patch compatibility for the detected MicroG variant, and Cortex detected or not (org.cortex.terminal). Every indicator reads the real state, nothing is decorative.
- MicroG RE Lite itself is not changed by this release.

Prepared with the help of an AI and tested by myself.

# Français

## Morphe Manager Extended 2.8.0 — parcours débutant automatisé

- Version recommandée sélectionnée automatiquement, dernière APK téléchargée détectée, configuration JSON importable et exportable avec rappel de reconnexion au compte YouTube classique, retour arrière masqué en bas de l’écran, mentions « source inconnue » et Play Protect expliquées, compatibilité Android 10 et plus récent.

Préparé avec l'aide d'une IA et testé par moi-même.

## Morphe Manager Extended 2.8.0 — automated beginner flow

- Recommended version selected automatically, latest downloaded APK detected, JSON configuration import and export with a reminder to sign back in to the classic YouTube account, rollback hidden at the bottom of the screen, “unknown source” and Play Protect notices explained, Android 10 and newer supported.

Prepared with the help of an AI and tested by myself.

## Morphe Manager Extended 2.7.0 — onglet MicroG simplifié

- Carte MicroG courte, soit MicroG RE Lite, soit l’officiel, jamais les deux mélangés. Petit bouton « Vérifier les mises à jour » en haut de la carte, vérification automatique chaque semaine, bouton d’installation de la mise à jour seulement quand une mise à jour existe vraiment.

Préparé avec l'aide d'une IA et testé par moi-même.

## Morphe Manager Extended 2.7.0 — simplified MicroG tab

- Short MicroG card: either MicroG RE Lite or the official build, never both mixed together. Small “Vérifier les mises à jour” button at the top of the card, automatic weekly check, and the update install button only appears when an update really exists.

Prepared with the help of an AI and tested by myself.

## Morphe Manager Extended 2.5.0 — renommage et passerelle MicroG

- L’application s’appelle Morphe Manager Extended, plus Duo, et le dépôt public GitHub a été renommé en conséquence. PotHelper est bien l’application dédiée officielle de MorpheApp, téléchargée depuis son GitHub officiel.

Préparé avec l'aide d'une IA et testé par moi-même.

## Morphe Manager Extended 2.5.0 — rename and MicroG gateway

- The application is now called Morphe Manager Extended, no longer Duo, and the public GitHub repository was renamed accordingly. PotHelper is MorpheApp’s official companion application, downloaded from its official GitHub.

Prepared with the help of an AI and tested by myself.

## Morphe Manager Extended 2.4.0 — bouton PoToken

- Section « PoToken (PotHelper) » dans l’onglet MicroG RE, juste sous les mises à jour MicroG : le bouton télécharge la dernière version officielle de PotHelper, vérifie son empreinte SHA-256, puis ouvre l’installateur Android. Application dédiée installée à côté de MicroG, sans fusion et sans intégration de clés.

Préparé avec l'aide d'une IA et testé par moi-même.

## Morphe Manager Extended 2.4.0 — PoToken button

- “PoToken (PotHelper)” section in the MicroG RE tab, just below the MicroG updates: the button downloads the latest official PotHelper, verifies its SHA-256 fingerprint, then opens the Android installer. A dedicated application installed beside MicroG, with no fusion and no key integration.

Prepared with the help of an AI and tested by myself.

## Morphe Manager Extended 2.3.0 — MicroG officiel embarqué et intitulés corrigés

- MicroG RE officiel embarqué tel quel, jamais re-signé, parce que les patchs officiels YouTube et YouTube Music vérifient sa signature. Indication « Installer MicroG d’abord » sur les cartes YouTube et YouTube Music quand MicroG reconnu est absent. Intitulés de la navigation basse toujours affichés.

Préparé avec l’aide d’une IA et tested by myself.

## Morphe Manager Extended 2.3.0 — embedded official MicroG and fixed labels

- Official MicroG RE embedded as-is, never re-signed, because the official YouTube and YouTube Music patches verify its signature. “Installer MicroG d’abord” hint on the YouTube and YouTube Music cards when a recognized MicroG is missing. Bottom navigation labels always shown.

Prepared with the help of an AI and tested by myself.

## 2.6.0 — 25 décembre 2026

- MicroG RE Lite reconnu par Morphe Manager Extended, même installé manuellement ; plus d'incitation à désinstaller.
- Bandeau de téléchargement PotHelper transitoire, effacé après téléchargement.
- Navigation basse adaptative DPI / taille d'écran / taille d'écriture : libellés proportionnels et auto-réduits, plus de troncature « Applications » / « Paramètres ».

# English

## 2.6.0 — 25 December 2026

- MicroG RE Lite recognized by Morphe Manager Extended, even when installed manually; no more uninstall prompt.
- Transient PotHelper download banner, cleared after download.
- Adaptive bottom navigation for DPI / screen size / font size: proportional auto-shrinking labels, no more truncated "Applications" / "Settings".

# Français

## 2.2.0 — 25 déc. 2026
- Optimisations stabilisantes : statut MicroG revérifié au retour, ancien+nouveau MicroG affichés, téléchargement SHA-256 vérifié, extraction atomique, version unique, compilation incrémentale, quotidien sauté si rien de nouveau, APK allégée.
- Stabilizing optimizations: MicroG status rechecked on return, old+new MicroG shown, SHA-256 download check, atomic extraction, single version source, incremental build, daily skip, smaller APK.


## 2.1.0
- MicroG RE Extended recompilé depuis la dernière dev officielle 8.0.0-dev.1 (package `app.morphe.android.gms`), invisible sans lanceur, bouton Huawei masqué, service d'origine conservé.
- Paramètre Compte ajouté ; passerelle retour sous-paramètre MicroG directe vers Duo refaite ; mini-tuto une seule case sans flèches.
- Morphe Manager stable, sélection des patchs preview conservée. Asset MicroG en release = secours manuel seulement.

## 2.0.0
- Applications stables : Morphe Manager stable + MicroG RE stable ; sélection des patchs preview conservée dans Sources.
- Dernière version officielle stable repatchée/modifiée automatiquement chaque jour, OTA Duo après signature/vérification.
- Version MicroG embarquée clarifiée selon version installée.
- Informations nettoyées non cliquables sans flèches ; mini-tuto avec flèches d'étapes.
- Entrées Huawei masquées, service origine conservé dans MicroG stable.

## 1.9.0
- GMS invisible sans lanceur, passerelle retour MicroG vers Duo.

## 1.8.0
- Skip retour MicroG, interface native de mise à jour masquée.

# English

## 2.1.0
- MicroG RE Extended rebuilt from latest official dev 8.0.0-dev.1 (package `app.morphe.android.gms`), invisible launcher-less, Huawei button hidden, original service kept.
- Account setting added; MicroG sub-setting return gateway straight to Duo rebuilt; single-box mini-tutorial without arrows.
- Stable Morphe Manager, preview patch selection kept. MicroG release asset = manual fallback only.

## 2.0.0
- Stable applications: stable Morphe Manager + stable MicroG RE; preview patch selection kept in Sources.
- Latest official stable release automatically repatched/modified daily, Duo OTA after signing/verification.
- Embedded MicroG version clarified against installed version.
- Cleaned non-clickable information without arrows; mini-tutorial with step arrows.
- Huawei entry points hidden, original service kept in stable MicroG.

## 1.9.0
- Invisible launcher-less GMS, MicroG return gateway to Duo.

## 1.8.0
- MicroG return skip, native update interface hidden.

## 1.7.0
- Huawei button hidden, original Huawei service kept (fast compromise).
- Material 3 drawer channel menus, current configuration in dynamic card.
- MicroG back returns to Duo, MicroG home removed in Duo mode.
- arm64-only MicroG, Shizuku flag, installers.
