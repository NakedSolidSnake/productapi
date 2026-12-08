#!/usr/bin/env bash

set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
AUTH_URL="${BASE_URL%/}/auth/token"
CHAT_URL="${BASE_URL%/}/ai/chat"
USERNAME="${APP_SECURITY_OPERATOR_USERNAME:-operator}"
PASSWORD="${APP_SECURITY_OPERATOR_PASSWORD:-change-me}"
MESSAGE="${MESSAGE:-Say hello in one sentence.}"
TEMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TEMP_DIR"' EXIT

AUTH_PAYLOAD="$(printf '{"username":"%s","password":"%s"}' "$USERNAME" "$PASSWORD")"
AUTH_RESPONSE="$(curl --silent --show-error --fail-with-body --request POST "$AUTH_URL" \
    --header 'Content-Type: application/json' \
    --data "$AUTH_PAYLOAD")"
TOKEN="$(printf '%s' "$AUTH_RESPONSE" | sed -nE 's/.*"accessToken":"([^"]+)".*/\1/p')"

if [[ -z "$TOKEN" ]]; then
    echo "FAIL: authentication response did not contain an access token" >&2
    exit 1
fi

status="$(curl --silent --show-error --request POST "$CHAT_URL" \
    --header "Authorization: Bearer $TOKEN" \
    --header 'Content-Type: application/json' \
    --data "$(printf '{"message":"%s"}' "$MESSAGE")" \
    --output "$TEMP_DIR/chat.json" \
    --write-out '%{http_code}')"

if [[ "$status" != "200" ]]; then
    echo "FAIL: POST $CHAT_URL returned $status; expected 200" >&2
    cat "$TEMP_DIR/chat.json" >&2
    exit 1
fi

cat "$TEMP_DIR/chat.json"
