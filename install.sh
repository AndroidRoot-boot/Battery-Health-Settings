#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail

PREFIX="${PREFIX:-/data/data/com.termux/files/usr}"
RAW_BASE="https://raw.githubusercontent.com/AndroidRoot-boot/Battery-Health-Settings/main"

echo "[1/3] Installing dependencies..."
pkg install -y curl termux-api jq

echo "[2/3] Installing battery command..."
mkdir -p "$PREFIX/bin"
curl -fL "$RAW_BASE/termux/battery?v=1.2.0" -o "$PREFIX/bin/battery"
chmod 700 "$PREFIX/bin/battery"

echo "[3/3] Checking installation..."
if command -v battery >/dev/null 2>&1; then
  echo "Battery command installed at: $PREFIX/bin/battery"
  "$PREFIX/bin/battery" version
else
  echo "Installed to $PREFIX/bin/battery"
fi

echo
echo "Run:"
echo "  battery"
echo "  battery info"
echo "  battery info -l UID1000"
echo
echo "Make sure the Termux:API Android companion app is installed."
echo "UID1000 mode is diagnostic only; it does not grant system privileges."
