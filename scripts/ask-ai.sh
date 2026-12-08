#!/usr/bin/env bash

set -euo pipefail

BASE_URL="${BASE_URL:-http://localhost:8080}"
AUTH_URL="${BASE_URL%/}/auth/token"
CHAT_URL="${BASE_URL%/}/ai/chat"
USERNAME="${APP_SECURITY_CLIENT_USERNAME:-client}"
PASSWORD="${APP_SECURITY_CLIENT_PASSWORD:-change-me}"
MESSAGE="${MESSAGE:-${*:-Tell me something interesting about this API.}}"

AUTH_PAYLOAD="$(printf '{"username":"%s","password":"%s"}' "$USERNAME" "$PASSWORD")"
AUTH_RESPONSE="$(curl --silent --show-error --fail-with-body --request POST "$AUTH_URL" \
    --header 'Content-Type: application/json' \
    --data "$AUTH_PAYLOAD")"
TOKEN="$(printf '%s' "$AUTH_RESPONSE" | sed -nE 's/.*"accessToken":"([^"]+)".*/\1/p')"

if [[ -z "$TOKEN" ]]; then
    echo "FAIL: authentication response did not contain an access token" >&2
    exit 1
fi

escaped_message="${MESSAGE//\\/\\\\}"
escaped_message="${escaped_message//\"/\\\"}"
escaped_message="${escaped_message//$'\n'/\\n}"
escaped_message="${escaped_message//$'\r'/\\r}"

curl --silent --show-error --fail-with-body --request POST "$CHAT_URL" \
    --header "Authorization: Bearer $TOKEN" \
    --header 'Content-Type: application/json' \
    --data "{\"message\":\"$escaped_message\"}"
echo
