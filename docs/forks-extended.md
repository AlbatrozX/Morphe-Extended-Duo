# Morphe Extended Duo — forks intégrés, séparément

Ordre suivi, vision Lucas : 1) Morphe Manager compilé avec ses forks = nouvelle version Morphe Manager Extended ; 2) en parallèle MicroG RE compilé avec ses forks/maintenance = nouvelle version MicroG RE Extended ; 3) fusion des deux nouvelles versions en une seule grosse nouvelle version Morphe Extended Duo.

## 1. Morphe Manager Extended

Base officielle : MorpheApp/morphe-manager 2.12.0 stable, GPL-3.0 + NOTICE (fork marqué différent, nom/logo Morphe non revendiqués).

### BlazeFTL/Morphe_Fork — auteur BlazeFTL
- Favoris de patchs épinglés en haut et mémorisés dans les sauvegardes de réglages.
- Sélection rapide en mode expert : tout / recommandé / dernière sélection / aucun.
- Sources de patchs épinglées, conservées après suppression/réajout.
- Page Sources nettoyée : recherche, tri, filtre.
- Cadence de vérification des mises à jour de patchs : chaque lancement, 3/6/12/24 h.
- Chargement parallèle.
- Exclu : « Skip APK signing » (APK patchée non signée, signature d'origine conservée) — risqué, refusé.

### rushiranpise/helper-for-morphe — auteur Rushi Ranpise (rushiranpise), GPL-3.0
- Compagnon officiel par intent, pas un fork du manager.
- Aide au téléchargement de l'APK originale : APKMirror, Uptodown, APKPure, APKCube, Morphe Link.
- Vérification SHA-256 / manifest, splits XAPK/APKS/APKM gardant leur extension.
- Intégration Duo : bloc optionnel, jamais activé sans confiance explicite dans Morphe.

### Refusés Morphe
- prtmN5H1/NP-morphe : modifications IA, UI pouvant casser, base en retard.
- The-FunMan/oru et forks 0 commit d'avance : rien à prendre.

## 2. MicroG RE Extended

Base officielle : MorpheApp/MicroG-RE 7.6.2 stable arm64-v8a, Apache-2.0. Package conservé `app.revanced.android.gms` pour être reconnu par les applications patchées.

### fangkampanat/MicroG-RE-BYD — auteur fangkampanat
- Correctifs Maps déjà fusionnés en amont (PR #272), fork retiré : déjà dans la base officielle, crédit conservé.

### Aucun autre fork intégré, sélection rigoureuse
- johnneerdael/MicroG-RE-TV : D-pad TV inutile sur téléphone Samsung, don silencieux de tokens — risque sécurité, refusé.
- FiorenMas/MicroG-RE : très en retard, obsolète.
- Utsavrajputt/MicroG-24 : correctifs Realme/OPPO/OnePlus, non pertinent Samsung.
- MicroG RE Extended = base officielle recompilée + maintenance Extended (canaux, vérification package/signature, rebuild automatique), réévaluation à chaque release amont.

## 3. Fusion Morphe Extended Duo

Les deux nouvelles versions Extended sont embarquées dans une seule APK mixte Morphe Extended Duo (`com.albatrozx.morpheextendedduo`), interface commune, canaux stable/preview indépendants, script de compatibilité, compilation automatique à chaque changement amont.

Signatures : clés stables propres Lucas pour Duo et versions Extended. Rupture avec les signatures officielles acceptée par Lucas : désinstaller les versions officielles, perte données/comptes MicroG et réglages Morphe non sauvegardés, puis mises à jour Extended par-dessus sans réinstaller.

Aucun YouTube patché intégré ni distribué. Rien publié sur GitHub sans go de Lucas.
