# Français

## Structure réelle

1. Descriptions et fichiers du dépôt d'abord, compilation ensuite.
2. Dépôt public : vitrine, documentation, JSON OTA, releases signées. Aucun secret.
3. Dépôt privé de travail : scripts de patch et workflow de compilation séquentielle avec cache.
4. Compilation : clone des bases amont Morphe Manager (GPL-3.0) et MicroG RE (Apache-2.0), application des patchs Extended, MicroG arm64 sans icône, signature clé stable hors dépôt, publication OTA.
5. Stable uniquement depuis Duo 2.0.0 : Morphe Manager stable + MicroG RE stable, aucun choix de version ; les boutons natifs de préversion sont masqués/coupés et les anciennes préférences preview sont ramenées à stable.
6. Huawei : dans MicroG stable 7.6.2, le service d'origine reste présent mais le bouton de connexion est masqué. Sa disparition observée vient du nouveau MicroG 8.0.0-dev.1 officiel, qui change aussi de package (`app.morphe.android.gms`) ; Duo stable garde l'ancien package `app.revanced.android.gms`.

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
5. Stable only since Duo 2.0.0: stable Morphe Manager + stable MicroG RE, no version choice; native prerelease toggles are hidden/disabled and old preview preferences are reset to stable.
6. Huawei: in stable MicroG 7.6.2 the original service remains present but its sign-in button is hidden. Its observed disappearance comes from official new MicroG 8.0.0-dev.1, which also changes package (`app.morphe.android.gms`); stable Duo keeps the old `app.revanced.android.gms` package.

## Possible / limitations

- Possible: MicroG sub-setting back navigation straight to Duo with no MicroG home, launcher-less icon-less MicroG, daily automatic stable rebuilds.
- Limitation: a true non-uninstallable system service is impossible without root, a system partition or Device Owner; closest approximation is an invisible service app keeping package `app.revanced.android.gms`.
- Limitation: if official MicroG stays installed it ignores the return gateway; install the embedded MicroG Extended.
- Limitation: an app already patched as preview may require new MicroG 8; repatch it as stable for Duo 2.0.0, or follow the official migration without uninstalling old MicroG before accounts are copied.

Prepared with the help of an AI and tested by myself.
