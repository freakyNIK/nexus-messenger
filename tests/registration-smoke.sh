#!/usr/bin/env bash
set -euo pipefail
# Only synthetic local accounts. Each run leaves one test account in the development DB.
base=http://127.0.0.1:8080/api/v1/auth/register
user="smoke_$(openssl rand -hex 8)"
password="synthetic-only-$(openssl rand -hex 16)"
body=$(mktemp)
trap 'rm -f "$body"' EXIT

post() {
  curl --silent --show-error --max-time 20 -o "$body" -w '%{http_code}' \
    -H 'Content-Type: application/json' --data "$1" "$base"
}

expect() {
  if [[ "$1" != "$2" ]]; then
    printf 'FAIL: expected HTTP %s, got %s\n' "$2" "$1" >&2
    exit 1
  fi
}

payload=$(printf '{"username":"%s","password":"%s"}' "$user" "$password")
expect "$(post "$payload")" 201
python3 - "$body" "$user" <<'PY'
import json, sys, uuid
with open(sys.argv[1]) as f:
    response = json.load(f)
assert set(response) == {"id", "username"}, response
assert response["username"] == sys.argv[2]
uuid.UUID(response["id"])
PY
expect "$(post "$payload")" 409
expect "$(post '{"username":"bad username","password":"short"}')" 400
expect "$(post '{"username":')" 400
printf 'PASS: registration 201, duplicate 409, invalid/malformed 400, public response fields only\n'
