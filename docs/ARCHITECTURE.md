# Français

## Structure réelle

1. Descriptions et fichiers du dépôt d'abord, compilation ensuite.
2. Dépôt public : vitrine, documentation, JSON OTA, releases signées. Aucun secret.
3. Dépôt privé de travail : scripts de patch et workflow de compilation séquentielle avec cache.
4. Compilation : clone des bases amont Morphe Manager (GPL-3.0) et MicroG RE (Apache-2.0), application des patchs Extended, MicroG arm64 sans icône, signature clé stable hors dépôt, publication OTA.
5. Depuis Duo 2.1.0 : Morphe Manager stable + MicroG RE Extended recompilé depuis la dernière dev officielle (8.0.0-dev.1, `app.morphe.android.gms`) ; aucun choix de canal dans Duo, sélection des patchs preview dans Sources. Asset MicroG en release = secours manuel seulement.
6. Huawei : bouton masqué, service d'origine conservé dans le code MicroG Extended. Ancien package `app.revanced.android.gms` et nouveau `app.morphe.android.gms` peuvent coexister ; ne pas désinstaller l'ancien avant copie des comptes si migration officielle.

## Possible / limitations

- Possible : retour d'un sous-paramètre MicroG directement vers Duo sans accueil MicroG, MicroG sans lanceur ni icône, recompilation automatique quotidienne des versions stables.
- Limitation : vrai service système non désinstallable impossible sans root, partition système ou Device Owner ; approximation maximale = application invisible de service, package `app.revanced.android.gms` conservé.
- Limitation : si le MicroG officiel reste installé, il ignore la passerelle retour ; installer le MicroG Extended embarqué.
- Limitation : une application déjà patchée en preview peut exiger le nouveau MicroG 8 ; elle doit être repatchée en stable pour Duo 2.0.0, ou suivre la migration officielle sans désinstaller l'ancien MicroG avant la copie des comptes.

Préparé avec l'aide d'une IA et testé par moi-même.

# English

## Real structure

1. Repository descriptions and files first, compilation afterwards.
2. Public repository: showcase, documentation, OTA JSON, signed releases. No secret.
3. Private work repository: patch scripts and sequential cached build workflow.
4. Build: clone upstream Morphe Manager (GPL-3.0) and MicroG RE (Apache-2.0), apply Extended patches, arm64 no-icon MicroG, stable signing key outside the repository, OTA publication.
5. Since Duo 2.1.0: stable Morphe Manager + MicroG RE Extended rebuilt from the latest official dev (8.0.0-dev.1, `app.morphe.android.gms`); no channel choice in Duo, preview patch selection in Sources. MicroG release asset = manual fallback only.
6. Huawei: button hidden, original service kept in MicroG Extended code. Old `app.revanced.android.gms` and new `app.morphe.android.gms` packages can coexist; do not uninstall the old one before accounts are copied if following the official migration.

## Possible / limitations

- Possible: MicroG sub-setting back navigation straight to Duo with no MicroG home, launcher-less icon-less MicroG, daily automatic stable rebuilds.
- Limitation: a true non-uninstallable system service is impossible without root, a system partition or Device Owner; closest approximation is an invisible service app keeping package `app.revanced.android.gms`.
- Limitation: if official MicroG stays installed it ignores the return gateway; install the embedded MicroG Extended.
- Limitation: an app already patched as preview may require new MicroG 8; repatch it as stable for Duo 2.0.0, or follow the official migration without uninstalling old MicroG before accounts are copied.

Prepared with the help of an AI and tested by myself.
