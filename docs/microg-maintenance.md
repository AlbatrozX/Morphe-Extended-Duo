# MicroG RE — audit forks / maintenance (24 déc. 2026)

Verdict rigoureux : **aucun patch fork intégré dans l'APK embarquée**. Raison signature : MicroG RE officiel est signé `0b6c9515…43e7`, package `app.revanced.android.gms`. Recompiler MicroG avec un patch fork imposerait la clé Lucas : plus de mise à jour par-dessus l'officiel, désinstallation/perte de données probable, risque de rejet par les applis qui vérifient la signature. Les optimisations ne sont adoptées que lorsqu'elles sont fusionnées en amont MorpheApp/MicroG-RE, puis récupérées par la compilation automatique.

Forks vérifiés :
- `fangkampanat/MicroG-RE-BYD` : retiré, correctifs Maps déjà fusionnés en amont (PR #272), utiliser l'officiel.
- `johnneerdael/MicroG-RE-TV` : 7 commits d'avance, 199 de retard ; D-pad TV utile TV seulement, don silencieux de tokens YouTube à une appli = risque sécurité, refusé.
- `FiorenMas/MicroG-RE` : 1786 commits de retard, obsolète.
- `Utsavrajputt/MicroG-24` : correctifs Realme/OPPO/OnePlus, icône cachée, auto-update maison ; non pertinent Samsung, signature inconnue, refusé.
- Amont `microg/GmsCore` : Morphe RE est déjà le fork maintenu actif (preview 7.6.3-dev.6 le 23 déc. 2026) ; suivre ses releases stable/preview suffit.

Maintenance intégrée au projet mixte : surveillance stable/preview des deux amonts, vérification package + signature officielle avant toute installation, canaux indépendants, rebuild automatique. Réévaluer un fork seulement s'il apporte un correctif Samsung/Android récent, auditable, et idéalement fusionné en amont.
