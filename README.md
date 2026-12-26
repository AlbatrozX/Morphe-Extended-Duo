# Français

**Morphe Manager Extended 2.8.6 — Morphe stable, MicroG RE Lite par défaut, MicroG RE officiel embarqué en secours, bouton PotHelper officiel, patchs preview sélectionnables**

Préparé avec l’aide d’une IA et testé par moi-même.

Fork non officiel de Lucas Soboul (AlbatrozX) : **Morphe Manager Extended** (anciennement Morphe Extended Duo), package inchangé, package `com.albatrozx.morpheextendedduo`, installation à côté du Morphe Manager classique.

- Interface Morphe Manager classique, onglet **MicroG RE** en navigation basse.
- **Tiroir add-on** : dans l’onglet MicroG RE, le bouton puzzle « Informations de l’add-on », à droite de « Vérifier les mises à jour », ouvre et referme le détail de l’application complémentaire MicroG RE Lite : état réel, déclaration add-on lue dans l’APK, architecture et Android du téléphone, compatibilité Morphe et patchs.
- **Téléchargement de la version recommandée** : plus de menu « Besoin d’aide pour trouver l’APK ? » ni de menu de choix de version, la version recommandée est sélectionnée automatiquement. Le bouton « Télécharger » ouvre un petit tutoriel, puis le bouton « Télécharger l’APK » en bas ouvre la page du site dans une fenêtre internet séparée, à côté de l’application et en mode WebView Android, à la place du navigateur : on descend soi-même jusqu’au bouton « Télécharger » de la page et on appuie dessus manuellement. Si la bonne version est déjà dans Téléchargements, elle est réutilisée directement, sans retéléchargement. Après le patchage et l’installation, l’écran de réussite rappelle la reconnexion au compte YouTube classique dans MicroG, dans tous les cas. « Optimiser pour mon architecture » et « Boost installation / RAM » sont cochés par défaut dans les paramètres du patcher.
- **MicroG RE Lite par défaut** : quand aucun MicroG n'est installé, « Installer MicroG RE Lite » et l'étape 2 de « Tout préparer automatiquement » téléchargent MicroG RE Lite, le projet de Lucas lié à son GitHub (AlbatrozX/MicroG-RE-Lite), empreinte SHA-256 vérifiée. Le MicroG RE officiel (Morphe MicroG) embarqué n'est plus installé en silence : il reste uniquement en secours clairement étiqueté dans les paramètres avancés masqués / retour arrière. Si YouTube patché affiche « Le MicroG installé n’est pas recommandé par Morphe », c’est normal avec MicroG RE Lite : appuie sur « Ignorer » et ne désinstalle pas MicroG, parce que les patchs Morphe officiels attendent le certificat du MicroG RE officiel alors que Lite est signée par Lucas. Aucun contournement de signature n’est intégré.
- **Migration depuis les versions officielles** : Morphe Manager Extended s’installe à côté du Morphe Manager officiel sans le remplacer ni effacer sa configuration, parce que les paquets sont différents ; ses propres mises à jour s’installent par-dessus lui-même. MicroG RE Lite a le même paquet que le MicroG RE officiel mais une signature différente, donc Android interdit l’installation par-dessus : passer de l’un à l’autre demande une désinstallation, avec perte des comptes MicroG puis reconnexion. L’onglet MicroG RE détecte les versions officielles, explique la marche à suivre et permet de sauvegarder la configuration Extended avant toute désinstallation.
- **Mode simple par défaut** : le mode expert est désactivé par défaut, avec la version recommandée et la présélection recommandée des patchs ; un choix expert explicite dans les paramètres est ensuite conservé.
- MicroG RE **invisible** : variante sans icône, pas de page d'accueil, service géré depuis Morphe Manager Extended, sous-paramètres seulement (chaque bouton ouvre son écran précis).
- **Versions** : Morphe Manager stable + MicroG RE Extended recompilé depuis la dernière dev officielle (8.0.0-dev.1, package `app.morphe.android.gms`), aucun choix de canal ; sélection des patchs preview conservée dans Sources.
- **Asset MicroG-RE-Extended.apk en release** : secours manuel seulement, au cas où. Normalement MicroG s'installe depuis Morphe Manager Extended. Clone Extended signé Lucas Soboul (pas la signature officielle), bouton Huawei masqué, service Huawei d'origine conservé.
- BlazeFTL allégé : sources nettoyées et chargement parallèle facultatif seulement.
- Détection automatique de l'architecture, double vérification avant installation.
- **PotHelper officiel** : bouton dans l'onglet MicroG RE qui télécharge l'application dédiée officielle MorpheApp/PotHelper depuis GitHub, empreinte vérifiée, installée à côté de MicroG. Ce n’est pas une version non officielle. À savoir : le dépôt PotHelper est archivé et Morphe indique qu’il est remplacé par MicroG RE 8.0 ou plus récent avec les derniers patchs ; le bouton reste utile pour les applications patchées qui le demandent encore.
- Mise à jour propre via ce dépôt GitHub (OTA), recherche quotidienne, jamais l'APK Morphe officiel incompatible.
- Aucune application patchée intégrée ni distribuée. Nom et logo Morphe non revendiqués, projet indépendant non affilié.

Licence : GPL-3.0 (base Morphe Manager), MicroG RE Apache-2.0.

![Aperçu](preview-fr.png)

[Vitrine](https://albatrozx.github.io/Morphe-Manager-Extended/) · [Télécharger](https://github.com/AlbatrozX/Morphe-Manager-Extended/releases/latest) · [Structure réelle et limitations](docs/ARCHITECTURE.md)

# English

**Morphe Manager Extended 2.8.6 — stable Morphe, MicroG RE Lite by default, embedded official MicroG RE as fallback, official PotHelper button, selectable preview patches**

Prepared with the help of an AI and tested by myself.

Unofficial fork by Lucas Soboul (AlbatrozX): Morphe Manager Extended + MicroG RE Extended in **one single application**, package `com.albatrozx.morpheextendedduo`, installs beside the classic Morphe Manager.

- Classic Morphe Manager interface, **MicroG RE** tab in bottom navigation.
- **Add-on drawer**: in the MicroG RE tab, the puzzle button “Informations de l’add-on”, to the right of “Vérifier les mises à jour”, opens and closes the companion MicroG RE Lite details: real state, add-on declaration read from the APK, phone architecture and Android version, Morphe and patch compatibility.
- **Recommended-version download**: no more “Need help finding the APK?” menu and no version-choice menu; the recommended version is selected automatically. The “Télécharger” button opens a small tutorial, then the “Télécharger l’APK” button at the bottom opens the site page in a separate internet window, beside the app, using Android WebView instead of the browser: you scroll down to the page’s own “Download” button and tap it manually. If the right version is already in Downloads, it is reused directly with no re-download. After patching and installing, the success screen reminds you to sign back in to your classic YouTube account in MicroG, in all cases. “Optimize for my architecture” and “Boost installation / RAM” are checked by default in the patcher settings.
- **MicroG RE Lite by default**: when no MicroG is installed, "Installer MicroG RE Lite" and step 2 of "Tout préparer automatiquement" download MicroG RE Lite, Lucas's project linked to his GitHub (AlbatrozX/MicroG-RE-Lite), SHA-256 fingerprint verified. The embedded official MicroG RE (Morphe MicroG) is no longer installed silently: it remains only as a clearly labelled fallback in the hidden advanced settings / rollback. Patched YouTube may show a signature warning with Lite: that is normal.
- **Invisible** MicroG RE: no-icon variant, no home page, service managed from Morphe Manager Extended, sub-settings only.
- **Versions**: stable Morphe Manager + MicroG RE Extended rebuilt from the latest official dev (8.0.0-dev.1, package `app.morphe.android.gms`), no channel choice; preview patch selection kept in Sources.
- **MicroG-RE-Extended.apk release asset**: manual fallback only, just in case. MicroG normally installs from Morphe Manager Extended. Extended clone signed by Lucas Soboul (not the official signature), Huawei button hidden, original Huawei service kept.
- Slim BlazeFTL: cleaned Sources and optional parallel loading only.
- Automatic architecture detection, double verification before install.
- **Official PotHelper**: button in the MicroG RE tab downloads the official MorpheApp/PotHelper companion app from GitHub, fingerprint verified, installed beside MicroG. It is not an unofficial version. Note: the PotHelper repository is archived and Morphe says it is superseded by MicroG RE 8.0 or newer with the latest patches; the button remains useful for patched applications that still ask for it.
- Own updates through this GitHub repository (OTA), daily check.
- No patched app bundled or distributed. Morphe name and logo not claimed, independent unaffiliated project.

License: GPL-3.0 (Morphe Manager base), MicroG RE Apache-2.0.

![Preview](preview-en.png)

[Showcase](https://albatrozx.github.io/Morphe-Manager-Extended/) · [Download](https://github.com/AlbatrozX/Morphe-Manager-Extended/releases/latest) · [Real structure and limitations](docs/ARCHITECTURE.md)

## Installation simple et sécurité (débutants)

- **Android 10 et plus récent** sont pris en charge (l'application demande au minimum une version plus ancienne, donc Android 10+ fonctionne).
- Téléchargez l'APK **uniquement** depuis les releases GitHub de Lucas Soboul (AlbatrozX) : Morphe Manager Extended et MicroG RE Lite se mettent à jour depuis leurs dépôts GitHub respectifs, liés entre eux par la passerelle Paramètres MicroG intégrée.
- Android peut afficher « source inconnue » ou un avertissement Play Protect : c'est normal pour une application installée hors Play Store. Aucun contournement n'est fait : Android garde ses avertissements et vous confirmez chaque installation.
- Vérifiez l'empreinte **SHA-256** publiée avec chaque release et la signature stable de Lucas avant d'installer un fichier venu d'ailleurs. Ne téléchargez jamais ces applications depuis un site tiers.
- Projet indépendant et non officiel, sans affiliation avec Morphe, microG, Google ou YouTube. Licences des projets d'origine respectées (voir LICENSE / NOTICE). Aucun YouTube patché n'est intégré ni distribué.
- Parcours débutant : « Tout préparer automatiquement » guide la première installation, la version recommandée est sélectionnée automatiquement, le téléchargement se fait dans l'application (fenêtre guidée) et le fichier téléchargé est repris automatiquement pour continuer le patch.

## Easy install and safety (beginners)

- **Android 10 and newer** are supported (the app's minimum is older, so Android 10+ works).
- Download the APK **only** from Lucas Soboul's (AlbatrozX) GitHub releases: Morphe Manager Extended and MicroG RE Lite update from their respective GitHub repositories, linked by the built-in MicroG settings gateway.
- Android may show an "unknown source" or Play Protect warning: this is normal outside the Play Store. Nothing is bypassed: Android keeps its warnings and you confirm every install.
- Check the **SHA-256** fingerprint published with each release and Lucas's stable signature before installing a file from anywhere else. Never download these apps from a third-party site.
- Independent unofficial project, not affiliated with Morphe, microG, Google or YouTube. Upstream licences are respected (see LICENSE / NOTICE). No patched YouTube is bundled or distributed.
- Beginner flow: "Tout préparer automatiquement" guides first install, the recommended version is selected automatically, downloading happens inside the app (guided window) and the downloaded file is picked up automatically to continue patching.
