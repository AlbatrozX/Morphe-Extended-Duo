# Morphe Extended Duo — fork Lucas, non officiel

Préparé avec l'aide d'une IA et testé par moi-même.

Une seule application mixte, deux applications complètes collées l'une à l'autre dans une même grosse boîte :

## 1. Morphe Manager Extended
- Base officielle MorpheApp/morphe-manager 2.12.0 stable, package `app.morphe.manager`.
- Forks intégrés : BlazeFTL/Morphe_Fork adapté (favoris de patchs épinglés, sélection rapide expert, sources épinglées, page Sources nettoyée, cadence de vérification, chargement parallèle). « Skip APK signing » exclu.
- Helper optionnel rushiranpise/helper-for-morphe documenté, non intégré, confiance explicite seulement.
- Dépôt privé : AlbatrozX/Morphe-Manager-Extended (patch + workflow).

## 2. MicroG RE Extended
- Base officielle MorpheApp/MicroG-RE 7.6.2, package `app.revanced.android.gms`, arm64-v8a.
- Aucun fork externe sûr Samsung ; BYD déjà fusionné en amont. Modules Huawei exclus : inutiles hors Huawei, espace et bugs en moins.
- Dépôt privé : AlbatrozX/MicroG-RE-Extended.

## 3. Duo, la grosse boîte
- Package `com.albatrozx.morpheextendedduo`, version 1.2.0.
- Les deux APK Extended complètes sont embarquées, installables hors-ligne, ou téléchargeables par canal stable/preview indépendant pour chaque partie.
- Deux systèmes de mise à jour distincts, services distincts : Morphe et MicroG se mettent à jour séparément, chacun son canal, chacun son package.
- Signatures Extended stables, même clé pour les trois : mises à jour par-dessus entre versions Extended, sans désinstaller. Première installation Extended : désinstaller les officielles avant (signature différente, données/comptes à sauvegarder).
- APK universelle, détection automatique intégrée invisible : marque, modèle, Android et architecture détectés, bonne variante choisie pour ton système. Le système recompile automatiquement pour ton système, pas un universel aveugle.
- Double vérification différente avant installation : 1) package + signature Extended, 2) SHA-256 du fichier + anti-rollback (refus version plus ancienne, sauvegarde rollback).
- Optimisation espace raisonnable : Huawei retiré, une seule variante d'architecture embarquée, pas de grosses applis non système ajoutées.

## Automatisation compilation
- Recherche de mises à jour quotidienne, pas en direct : workflow GitHub Actions tous les jours 05:17 UTC dans chaque dépôt privé.
- Script auto-recherche : il demande à GitHub la dernière release stable amont, clone cette version, réapplique les patchs Extended, compile séquentiellement, produit l'APK en artefact. Si l'amont n'a pas bougé, rien de cassé ; si nouvelle version, nouvelle compilation Extended.
- Morphe : `.github/workflows/build-extended.yml` dans Morphe-Manager-Extended.
- MicroG et Duo : workflows quotidiens équivalents dans leurs dépôts privés.
- Signature finale stable appliquée avec la clé privée de Lucas, jamais publiée dans les dépôts.

Aucun YouTube patché intégré ni distribué. Rien de public pour l'instant, dépôts privés.
