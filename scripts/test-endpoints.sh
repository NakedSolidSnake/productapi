#!/usr/bin/env bash

set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
PRODUCTS_URL="${BASE_URL%/}/products"
AUTH_URL="${BASE_URL%/}/auth/token"
USERNAME="${APP_SECURITY_OPERATOR_USERNAME:-operator}"
PASSWORD="${APP_SECURITY_OPERATOR_PASSWORD:-change-me}"
TEMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TEMP_DIR"' EXIT

AUTH_PAYLOAD="$(printf '{"username":"%s","password":"%s"}' "$USERNAME" "$PASSWORD")"
AUTH_STATUS="$(curl --silent --show-error --request POST "$AUTH_URL" \
    --header 'Content-Type: application/json' \
    --data "$AUTH_PAYLOAD" \
    --output "$TEMP_DIR/auth.json" \
    --write-out '%{http_code}')"

if [[ "$AUTH_STATUS" != "200" ]]; then
    echo "FAIL: authentication returned $AUTH_STATUS" >&2
    cat "$TEMP_DIR/auth.json" >&2
    exit 1
fi

TOKEN="$(sed -nE 's/.*"accessToken":"([^"]+)".*/\1/p' "$TEMP_DIR/auth.json")"
if [[ -z "$TOKEN" ]]; then
    echo "FAIL: authentication response did not contain an access token" >&2
    cat "$TEMP_DIR/auth.json" >&2
    exit 1
fi

request() {
    local expected_status="$1"
    local method="$2"
    local url="$3"
    local body_file="$4"
    shift 4

    local actual_status
    actual_status="$(curl --silent --show-error --request "$method" "$url" \
        --header "Authorization: Bearer $TOKEN" \
        --output "$body_file" --write-out '%{http_code}' "$@")"

    if [[ "$actual_status" != "$expected_status" ]]; then
        echo "FAIL: $method $url returned $actual_status; expected $expected_status" >&2
        cat "$body_file" >&2
        exit 1
    fi

    echo "PASS: $method $url -> $actual_status"
}

CREATE_BODY='{"name":"Test Product","price":19.99,"amount":10}'
UPDATE_BODY='{"name":"Updated Product","price":24.99,"amount":7}'

echo "Testing $PRODUCTS_URL"

request 201 POST "$PRODUCTS_URL" "$TEMP_DIR/create.json" \
    --header 'Content-Type: application/json' \
    --data "$CREATE_BODY"

PRODUCT_ID="$(sed -nE 's/.*"id":"([^"]+)".*/\1/p' "$TEMP_DIR/create.json")"
if [[ -z "$PRODUCT_ID" ]]; then
    echo "FAIL: could not find the created product ID" >&2
    cat "$TEMP_DIR/create.json" >&2
    exit 1
fi

request 200 GET "$PRODUCTS_URL" "$TEMP_DIR/find-all.json"
request 200 PUT "$PRODUCTS_URL/$PRODUCT_ID" "$TEMP_DIR/update.json" \
    --header 'Content-Type: application/json' \
    --data "$UPDATE_BODY"
request 204 DELETE "$PRODUCTS_URL/$PRODUCT_ID" "$TEMP_DIR/delete.json"

echo "All endpoint tests passed. Product ID: $PRODUCT_ID"
