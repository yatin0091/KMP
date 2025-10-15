#!/bin/sh

SCRIPT_DIR="$(cd "$(dirname "$0")" && pwd)"
if command -v gradle >/dev/null 2>&1; then
  exec gradle "$@"
else
  echo "Gradle is not installed on this system." >&2
  exit 1
fi
