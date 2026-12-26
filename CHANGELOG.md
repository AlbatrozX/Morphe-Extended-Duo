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
