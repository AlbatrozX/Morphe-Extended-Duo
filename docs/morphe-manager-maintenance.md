# Morphe Manager 2 — audit forks / maintenance (24 déc. 2026)

Nom partie Morphe : **Morphe Manager 2**. Nom global proposé : **Morphe Manager 2 × MicroG RE** — fork Lucas, non officiel, nom/logo Morphe non revendiqués comme marque.

Verdict rigoureux : **aucun patch fork intégré dans l'APK Morphe embarquée**. Morphe Manager officiel est signé `0b6c9515…43e7`, package `app.morphe.manager`. Recompiler avec un patch fork imposerait la clé Lucas : plus de mise à jour par-dessus l'officiel, désinstallation/perte des données et du keystore de signature des applis patchées probable. Adoption seulement si fusionné en amont MorpheApp/morphe-manager, puis rebuild automatique.

Forks vérifiés :
- `BlazeFTL/Morphe_Fork` : actif, 185 commits d'avance annoncés, favoris + « skip signing ». Favoris intéressants à proposer en amont ; skip signing risqué, refusé. Signature fork inconnue.
- `prtmN5H1/NP-morphe` : modifications IA, bloque des tags amont, 269 commits de retard ; refusé.
- `The-FunMan/oru` : rebrand, 1070 commits de retard ; refusé.
- `rushiranpise`, `SysAdminDoc` et autres : 0 commit d'avance, 1200+ de retard ; rien à prendre.

Maintenance intégrée : surveillance stable/preview, vérification package + signature officielle, canaux indépendants Morphe Manager 2 / MicroG RE, rebuild automatique.
