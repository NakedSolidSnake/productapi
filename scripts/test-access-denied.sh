#!/usr/bin/env bash

set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
PRODUCTS_URL="${BASE_URL%/}/products"
RESPONSE_FILE="$(mktemp)"
trap 'rm -f "$RESPONSE_FILE"' EXIT

status="$(curl --silent --show-error --request GET "$PRODUCTS_URL" \
    --output "$RESPONSE_FILE" \
    --write-out '%{http_code}')"

if [[ "$status" != "401" ]]; then
    echo "FAIL: GET $PRODUCTS_URL returned $status; expected 401 Unauthorized" >&2
    cat "$RESPONSE_FILE" >&2
    exit 1
fi

echo "PASS: GET $PRODUCTS_URL denied access with HTTP 401"
