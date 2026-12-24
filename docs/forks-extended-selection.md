# Morphe Extended Duo — sélection forks à intégrer (24 déc. 2026)

Objectif Lucas : nouvelle application, bases/blocs officiels Morphe Manager + MicroG RE, forks cherchés et intégrés pour chacun, signatures stables propres Extended. Rupture signature officielle acceptée dans la tâche, migration à avertir : désinstallation des versions officielles, perte données/comptes MicroG et réglages/keystore Morphe si non sauvegardés, puis mises à jour Extended par-dessus avec clé Lucas stable.

## Morphe Manager Extended — base MorpheApp/morphe-manager 2.12.0 stable, GPL-3.0 + NOTICE

### À intégrer, sûrs
- **BlazeFTL/Morphe_Fork** (BlazeFTL) : favoris de patchs épinglés en haut + mémorisés dans backups réglages ; sélection rapide expert (tout / recommandé / dernière sélection / aucun) ; sources épinglées survivant suppression/réajout ; page Sources nettoyée recherche/tri/filtre ; cadence de vérification mises à jour patchs (chaque lancement, 3/6/12/24 h) ; chargement parallèle. Méthode du fork : script patchant un checkout amont frais, diffs petits, fichiers neufs — idéal pour rebuild automatique sans conflits. À adapter : identité Extended (package propre, nom Morphe Manager Extended, self-update vers releases Extended, pas vers BlazeFTL), exclure « skip signing » ci-dessous.
- **rushiranpise/helper-for-morphe** (Rushi Ranpise, GPL-3.0, pas un fork du manager, compagnon officiel par intent) : aide téléchargement APK original (APKMirror, Uptodown, APKPure, APKCube, Morphe Link), vérification SHA-256/manifest, splits XAPK/APKS/APKM gardant leur extension. Intégration : embarquer comme troisième bloc optionnel dans Duo + bouton confiance guidé, ou lier l'installation. Ne jamais l'activer sans confiance explicite dans Morphe.

### Refusés
- BlazeFTL « Skip APK signing » : APK patchée non signée, signature d'origine conservée — risqué, refusé.
- **prtmN5H1/NP-morphe** : modifications IA, UI pouvant casser, base 2.7.x en retard, bloque tags amont — refusé, idées seulement.
- **The-FunMan/oru**, rushiranpise/SysAdminDoc forks manager : rebrand ou 0 commit d'avance, 1000+ retard — rien à prendre.

## MicroG RE Extended — base MorpheApp/MicroG-RE 7.6.2 stable arm64, Apache-2.0

### À intégrer, sûrs
- Aucun fork MicroG RE actuel n'apporte de patch sûr pertinent Samsung/téléphone : le seul actif différent est TV. Sélection rigoureuse = base officielle + maintenance Extended (canaux stable/preview, vérification signature/package, rebuild auto), réévaluation à chaque release amont.
- **fangkampanat/MicroG-RE-BYD** : correctifs Maps déjà fusionnés amont PR #272, fork retiré — déjà dans la base officielle, crédit fangkampanat.

### Refusés
- **johnneerdael/MicroG-RE-TV** : D-pad TV (inutile téléphone Samsung), don silencieux de tokens — risque sécurité, refusé.
- **FiorenMas/MicroG-RE** : 1786 commits retard, obsolète.
- **Utsavrajputt/MicroG-24** : correctifs Realme/OPPO/OnePlus, auto-update maison — non pertinent Samsung, refusé.

## Compilation Extended — bloquée en attente accord explicite
Le contenu cloné Morphe/MicroG a échoué un contrôle de risque d'exécution : compiler exécute le code des repos/forks pendant le build. Aucune compilation Extended, aucun git/build/test dans les clones, tant que Lucas n'a pas dit explicitement, après cet avertissement, de continuer la compilation des versions Extended avec patchs forks ci-dessus et rupture de signature officielle/migration.

Plan dès accord : 1) Morphe Manager Extended = base officielle + patchs BlazeFTL sûrs adaptés, package propre, clé Lucas stable ; 2) MicroG RE Extended = base officielle recompilée clé Lucas stable, package app.revanced.android.gms conservé pour reconnaissance par les applis patchées ; 3) Duo 1.2.0 embarquant les deux Extended + helper optionnel, même clé Duo, versionCode croissant ; 4) vérification package/permissions/signatures/contenu ; 5) rien publié GitHub sans go, aucun YouTube patché.
