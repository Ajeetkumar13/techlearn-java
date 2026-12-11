#!/usr/bin/env bash
# Compiles every tutorial folder separately, then runs each class that has a main method.
# Used by GitHub Actions; you can run it locally too:  bash scripts/build-and-run.sh
set -euo pipefail

ROOT="$(cd "$(dirname "$0")/.." && pwd)"
OUT="$(mktemp -d)"
failed=0

# Extra arguments for programs that need them
args_for() {
  case "$1" in
    TinyApiServer) echo "--once" ;;
    ExecutionFlow) echo "Alice 30" ;;
    *) echo "" ;;
  esac
}

while IFS= read -r dir; do
  rel="${dir#"$ROOT"/}"
  mapfile -t sources < <(find "$dir" -maxdepth 1 -name '*.java' | sort)
  [ ${#sources[@]} -eq 0 ] && continue

  classes="$OUT/$rel"
  mkdir -p "$classes"
  echo "::group::$rel"
  if ! javac -Xlint:none -d "$classes" "${sources[@]}"; then
    echo "COMPILE FAILED: $rel"; failed=1; echo "::endgroup::"; continue
  fi

  for src in "${sources[@]}"; do
    grep -q 'public static void main' "$src" || continue
    cls="$(basename "$src" .java)"
    echo "--- java $cls $(args_for "$cls")"
    # shellcheck disable=SC2046
    if ! timeout 60 java -Dstdout.encoding=UTF-8 -cp "$classes" "$cls" $(args_for "$cls"); then
      echo "RUN FAILED: $rel/$cls"; failed=1
    fi
  done
  echo "::endgroup::"
done < <(find "$ROOT" -type f -name '*.java' -not -path '*/.git/*' -exec dirname {} \; | sort -u)

rm -rf "$OUT"
if [ "$failed" -ne 0 ]; then echo "Some examples failed."; exit 1; fi
echo "All examples compiled and ran."
