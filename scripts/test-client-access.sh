#!/usr/bin/env bash

set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
AUTH_URL="${BASE_URL%/}/auth/token"
PRODUCTS_URL="${BASE_URL%/}/products"
USERNAME="${APP_SECURITY_CLIENT_USERNAME:-client}"
PASSWORD="${APP_SECURITY_CLIENT_PASSWORD:-change-me}"
TEMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TEMP_DIR"' EXIT

AUTH_PAYLOAD="$(printf '{"username":"%s","password":"%s"}' "$USERNAME" "$PASSWORD")"
AUTH_STATUS="$(curl --silent --show-error --request POST "$AUTH_URL" \
    --header 'Content-Type: application/json' \
    --data "$AUTH_PAYLOAD" \
    --output "$TEMP_DIR/auth.json" \
    --write-out '%{http_code}')"

if [[ "$AUTH_STATUS" != "200" ]]; then
    echo "FAIL: client authentication returned $AUTH_STATUS" >&2
    cat "$TEMP_DIR/auth.json" >&2
    exit 1
fi

TOKEN="$(sed -nE 's/.*"accessToken":"([^"]+)".*/\1/p' "$TEMP_DIR/auth.json")"
if [[ -z "$TOKEN" ]]; then
    echo "FAIL: authentication response did not contain an access token" >&2
    exit 1
fi

get_status="$(curl --silent --show-error --request GET "$PRODUCTS_URL" \
    --header "Authorization: Bearer $TOKEN" \
    --output "$TEMP_DIR/get.json" \
    --write-out '%{http_code}')"

if [[ "$get_status" != "200" ]]; then
    echo "FAIL: client GET $PRODUCTS_URL returned $get_status; expected 200" >&2
    cat "$TEMP_DIR/get.json" >&2
    exit 1
fi

post_status="$(curl --silent --show-error --request POST "$PRODUCTS_URL" \
    --header "Authorization: Bearer $TOKEN" \
    --header 'Content-Type: application/json' \
    --data '{"name":"Client Attempt","price":1.00,"amount":1}' \
    --output "$TEMP_DIR/post.json" \
    --write-out '%{http_code}')"

if [[ "$post_status" != "403" ]]; then
    echo "FAIL: client POST $PRODUCTS_URL returned $post_status; expected 403" >&2
    cat "$TEMP_DIR/post.json" >&2
    exit 1
fi

echo "PASS: client can read products but cannot create products"
