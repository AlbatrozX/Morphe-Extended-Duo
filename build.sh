#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
JAVA_HOME="${JAVA_HOME:-$HOME/workspace/betachecker-modern/.tools/jdk-21.0.13.1+2}"
SDK="${ANDROID_SDK_ROOT:-$HOME/workspace/betachecker-modern/.tools/sdk}"
BT="$SDK/build-tools/35.0.0"; AJ="$SDK/platforms/android-35/android.jar"
export PATH="$JAVA_HOME/bin:$PATH"
PRIVATE="${MIXED_PRIVATE_DIR:-$HOME/workspace/morphe-microg-private}"
mkdir -p "$ROOT/dist" "$ROOT/build/classes" "$PRIVATE"; chmod 700 "$PRIVATE" || true
# Stable signing key: created once, reused forever. Passwords only in private props / CI secrets.
if [ -n "${KEYSTORE_B64:-}" ]; then echo "$KEYSTORE_B64" | base64 -d > "$PRIVATE/mixed-stable.keystore"; fi
if [ ! -f "$PRIVATE/keystore.properties" ]; then
  PW="$(python3 -c 'import secrets;print(secrets.token_urlsafe(32))')"
  printf 'storeFile=%s\nstorePassword=%s\nkeyAlias=morpheextendedduo\nkeyPassword=%s\n' "$PRIVATE/mixed-stable.keystore" "$PW" "$PW" > "$PRIVATE/keystore.properties"
  chmod 600 "$PRIVATE/keystore.properties"
fi
getprop(){ grep "^$1=" "$PRIVATE/keystore.properties" | cut -d= -f2-; }
STORE="${KEYSTORE_FILE:-$(getprop storeFile)}"; SPW="${KEYSTORE_PASSWORD:-$(getprop storePassword)}"
ALIAS="${KEY_ALIAS:-$(getprop keyAlias)}"; KPW="${KEY_PASSWORD:-$(getprop keyPassword)}"
if [ ! -f "$STORE" ]; then
  keytool -genkeypair -keystore "$STORE" -storetype PKCS12 -alias "$ALIAS" -keyalg RSA -keysize 4096 -validity 10950 \
    -storepass "$SPW" -keypass "$KPW" -dname "CN=Lucas Soboul (AlbatrozX), O=Morphe Extended Duo fork"
  chmod 600 "$STORE"
fi
rm -rf "$ROOT/build"; mkdir -p "$ROOT/build/classes" "$ROOT/dist"
javac -source 17 -target 17 -cp "$AJ" -d "$ROOT/build/classes" "$ROOT/app/src/main/java/com/albatrozx/morpheextendedduo/MainActivity.java"
"$BT/d8" --lib "$AJ" --output "$ROOT/build" $(find "$ROOT/build/classes" -name '*.class')
"$BT/aapt2" link -I "$AJ" --manifest "$ROOT/app/src/main/AndroidManifest.xml" -A "$ROOT/app/src/main/assets" -0 apk \
  --min-sdk-version 26 --target-sdk-version 35 --version-code 10100 --version-name 1.1.0 -o "$ROOT/build/unsigned.apk"
cd "$ROOT/build" && zip -q unsigned.apk classes.dex
"$BT/zipalign" -f -p 4 "$ROOT/build/unsigned.apk" "$ROOT/build/aligned.apk"
OUT="$ROOT/dist/Morphe-Extended-Duo-1.1.0.apk"
"$BT/apksigner" sign --ks "$STORE" --ks-pass "pass:$SPW" --ks-key-alias "$ALIAS" --key-pass "pass:$KPW" \
  --v1-signing-enabled false --v2-signing-enabled true --v3-signing-enabled true --out "$OUT" "$ROOT/build/aligned.apk"
"$BT/apksigner" verify --verbose --print-certs "$OUT"
"$BT/aapt" dump badging "$OUT" | head -20
sha256sum "$OUT" | tee "$ROOT/dist/SHA256SUMS.txt"
unzip -l "$OUT" | grep -E 'assets/embedded|classes.dex|AndroidManifest'
ls -lh "$OUT"
