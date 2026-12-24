# Français

## Structure réelle

1. Descriptions et fichiers du dépôt d'abord, compilation ensuite.
2. Dépôt public : vitrine, documentation, JSON OTA, releases signées. Aucun secret.
3. Dépôt privé de travail : scripts de patch et workflow de compilation séquentielle avec cache.
4. Compilation : clone des bases amont Morphe Manager (GPL-3.0) et MicroG RE (Apache-2.0), application des patchs Extended, MicroG arm64 sans icône, signature clé stable hors dépôt, publication OTA.
5. Quatre modes en un seul système : Morphe Stable/Preview x MicroG Stable/Preview, choisis uniquement dans l'onglet MicroG RE de Duo ; les boutons natifs de choix de version sont masqués/coupés pour éviter les doublons et les dépôts officiels incompatibles.
6. Huawei : service d'origine conservé, bouton non mis en avant (retrait total trop ancré, casse la compilation).

## Possible / limitations

- Possible : retour d'un sous-paramètre MicroG directement vers Duo sans accueil MicroG, MicroG sans lanceur ni icône, canaux unifiés, recompilation automatique quotidienne.
- Limitation : vrai service système non désinstallable impossible sans root, partition système ou Device Owner ; approximation maximale = application invisible de service, package `app.revanced.android.gms` conservé.
- Limitation : si le MicroG officiel reste installé, il ignore la passerelle retour ; installer le MicroG Extended embarqué.

Préparé avec l'aide d'une IA et testé par moi-même.

# English

## Real structure

1. Repository descriptions and files first, compilation afterwards.
2. Public repository: showcase, documentation, OTA JSON, signed releases. No secret.
3. Private work repository: patch scripts and sequential cached build workflow.
4. Build: clone upstream Morphe Manager (GPL-3.0) and MicroG RE (Apache-2.0), apply Extended patches, arm64 no-icon MicroG, stable signing key outside the repository, OTA publication.
5. Four modes in one system: Morphe Stable/Preview x MicroG Stable/Preview, chosen only in Duo's MicroG RE tab; native version toggles are hidden/disabled to avoid duplicates and incompatible official repositories.
6. Huawei: original service kept, button not promoted (full removal is too embedded and breaks the build).

## Possible / limitations

- Possible: MicroG sub-setting back navigation straight to Duo with no MicroG home, launcher-less icon-less MicroG, unified channels, daily automatic rebuilds.
- Limitation: a true non-uninstallable system service is impossible without root, a system partition or Device Owner; closest approximation is an invisible service app keeping package `app.revanced.android.gms`.
- Limitation: if official MicroG stays installed it ignores the return gateway; install the embedded MicroG Extended.

Prepared with the help of an AI and tested by myself.
