#!/data/data/com.termux/files/usr/bin/bash
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
PREFIX="${PREFIX:-/data/data/com.termux/files/usr}"

pkg install -y termux-api jq
install -Dm755 "$ROOT/termux/battery" "$PREFIX/bin/battery"

echo
echo "Installed command: battery"
echo "Try: battery"
echo "     battery info -l UID1000"
echo
echo "Note: install the Termux:API Android companion app too."
