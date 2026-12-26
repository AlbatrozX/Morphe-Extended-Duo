# Bot Morphe Manager Extended

Chaque jour, le bot vérifie Morphe Manager et MicroG RE stables. Si l'amont change, il réapplique les modifications établies de Lucas, compile sans secret, signe dans l'environnement protégé `release` limité à `main`, vérifie paquet, version et certificat, puis publie la release, le flux OTA et la vitrine. En cas d'échec, rien de cassé n'est publié et une issue visible est ouverte.
