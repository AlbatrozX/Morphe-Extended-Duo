# Français

## Morphe Extended Duo — Morphe Manager Extended + MicroG RE Extended — fork Lucas, non officiel

Préparé avec l'aide d'une IA et testé par moi-même.

Projet mixte unique **Morphe Extended Duo** (`com.albatrozx.morpheextendedduo`, APK `Morphe-Extended-Duo-1.1.0.apk`) : les deux applications complètes Morphe Manager Extended et MicroG RE Extended sont embarquées dans une seule APK mixte, avec interface de gestion, canaux stable/preview indépendants pour chaque côté, vérification de compatibilité, package et signature officiels avant installation.

Android impose un package par application installée : Morphe Manager garde `app.morphe.manager`, MicroG RE garde `app.revanced.android.gms`. C'est ce qui permet les mises à jour par-dessus, sans désinstaller et sans perdre les données. L'APK mixte utilise `com.albatrozx.morpheextendedduo`, la même clé de signature stable qu'avant et un `versionCode` toujours croissant. Le changement de package impose une réinstallation une seule fois ; ensuite les mises à jour se font par-dessus.

Embarqué dans la 1.1.0 : Morphe Manager 2.12.0 stable, MicroG RE 7.6.2 stable arm64-v8a. Les canaux preview/stable se téléchargent depuis les releases GitHub officielles MorpheApp.

Compilation automatique : `scripts/check_upstream.py` surveille l'amont, `.github/workflows/auto-rebuild.yml` reconstruit quand une version change. Rien n'est publié sans décision de Lucas.

Licences amont : Morphe Manager GPL-3.0 avec conditions NOTICE (nom/logo Morphe non revendiqués, fork marqué différent), MicroG RE Apache-2.0. Aucun YouTube patché n'est intégré ni distribué.

# English

## Morphe Extended Duo — Morphe Manager Extended + MicroG RE Extended — Lucas fork, unofficial

Prepared with AI assistance and tested by me.

Single mixed project **Morphe Extended Duo** (`com.albatrozx.morpheextendedduo`, APK `Morphe-Extended-Duo-1.1.0.apk`): both complete Morphe Manager Extended and MicroG RE Extended apps are embedded in one mixed APK, with a management interface, independent stable/preview channels for each side, compatibility, package and official-signature checks before install.

Android requires one package per installed app: Morphe Manager keeps `app.morphe.manager`, MicroG RE keeps `app.revanced.android.gms`. That enables in-place updates without uninstalling or losing data. The mixed APK uses `com.albatrozx.morpheextendedduo`, the same stable signing key as before and an always-increasing `versionCode`. The package change requires one reinstall; after that, updates install in place.

Embedded in 1.1.0: Morphe Manager 2.12.0 stable, MicroG RE 7.6.2 stable arm64-v8a. Stable/preview channels download from official MorpheApp GitHub releases.

Automatic rebuild: `scripts/check_upstream.py` watches upstream, `.github/workflows/auto-rebuild.yml` rebuilds when a version changes. Nothing is published without Lucas's decision.

Upstream licences: Morphe Manager GPL-3.0 with NOTICE conditions (Morphe name/logo not claimed, fork marked different), MicroG RE Apache-2.0. No patched YouTube is embedded or distributed.
