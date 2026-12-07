#!/usr/bin/env bash

set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
PRODUCTS_URL="${BASE_URL%/}/products"
AUTH_URL="${BASE_URL%/}/auth/token"
USERNAME="${APP_SECURITY_OPERATOR_USERNAME:-operator}"
PASSWORD="${APP_SECURITY_OPERATOR_PASSWORD:-change-me}"

AUTH_PAYLOAD="$(printf '{"username":"%s","password":"%s"}' "$USERNAME" "$PASSWORD")"
AUTH_RESPONSE="$(curl --silent --show-error --fail-with-body --request POST "$AUTH_URL" \
    --header 'Content-Type: application/json' \
    --data "$AUTH_PAYLOAD")"
TOKEN="$(printf '%s' "$AUTH_RESPONSE" | sed -nE 's/.*"accessToken":"([^"]+)".*/\1/p')"

if [[ -z "$TOKEN" ]]; then
    echo "FAIL: authentication response did not contain an access token" >&2
    exit 1
fi

products=(
    'Laptop Pro|4999.90|8'
    'Wireless Mouse|89.90|25'
    'Mechanical Keyboard|349.90|15'
    'USB-C Hub|159.90|20'
    '27-inch Monitor|1299.90|10'
    'Webcam Full HD|279.90|12'
    'Noise Cancelling Headphones|799.90|7'
    'Portable SSD|649.90|18'
    'Ergonomic Chair|1899.90|5'
    'Desk Lamp|119.90|30'
)

echo "Inserting ${#products[@]} products into $PRODUCTS_URL"

for product in "${products[@]}"; do
    IFS='|' read -r name price amount <<< "$product"
    payload="$(printf '{"name":"%s","price":%s,"amount":%s}' "$name" "$price" "$amount")"
    response_file="$(mktemp)"
    trap 'rm -f "$response_file"' EXIT

    status="$(curl --silent --show-error --request POST "$PRODUCTS_URL" \
        --header "Authorization: Bearer $TOKEN" \
        --header 'Content-Type: application/json' \
        --data "$payload" \
        --output "$response_file" \
        --write-out '%{http_code}')"

    if [[ "$status" != "201" ]]; then
        echo "FAIL: could not insert $name; received HTTP $status" >&2
        cat "$response_file" >&2
        exit 1
    fi

    id="$(sed -nE 's/.*"id":"([^"]+)".*/\1/p' "$response_file")"
    echo "Inserted: $name${id:+ ($id)}"
    rm -f "$response_file"
done

echo "Inserted all 10 products successfully."
