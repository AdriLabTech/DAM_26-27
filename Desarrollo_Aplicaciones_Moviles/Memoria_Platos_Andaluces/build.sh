#!/usr/bin/env bash
# Compila main.tex -> main.pdf.
# Intenta latexmk local y, si faltan paquetes (aqui pasa con plex-sans),
# repite con la imagen oficial de TeX Live en Podman.
set -uo pipefail
cd "$(dirname "$0")"

LATEXMK=(latexmk -pdf -interaction=nonstopmode -halt-on-error -file-line-error main.tex)
log=$(mktemp)

if command -v latexmk >/dev/null; then
    "${LATEXMK[@]}" >"$log" 2>&1 && ok=1 || ok=0
else
    ok=0
fi

if [ "${ok:-0}" -eq 0 ]; then
    echo "latexmk local no disponible o incompleto; usando TeX Live en Podman..."
    podman run --rm -v "$PWD":/doc:Z -w /doc docker.io/texlive/texlive:latest "${LATEXMK[@]}" >"$log" 2>&1 && ok=1 || ok=0
fi

if [ "$ok" -eq 1 ]; then
    echo "OK  -> $(pwd)/main.pdf"
    pdfinfo main.pdf | grep -E '^(Pages|Title)'
else
    echo "FALLO la compilacion. Primeros errores:"
    grep -E '^\./main\.tex:[0-9]+:' "$log" | head -15
    cp "$log" /tmp/latex-platos.log; echo "Log completo: /tmp/latex-platos.log"
    exit 1
fi
