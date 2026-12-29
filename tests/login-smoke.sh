#!/usr/bin/env bash
set -euo pipefail
# Local synthetic account; one account remains in the development DB per run.
base=http://127.0.0.1:8080/api/v1/auth
user="login_$(openssl rand -hex 8)"
missing="missing_$(openssl rand -hex 8)"
password="synthetic-only-$(openssl rand -hex 16)"
tmp=$(mktemp -d)
trap 'rm -rf "$tmp"' EXIT
post() {
  curl --silent --show-error --max-time 20 -o "$2" -w '%{http_code}' \
    -H 'Content-Type: application/json' --data "$3" "$base/$1"
}
expect() {
  if [[ "$1" != "$2" ]]; then
    printf 'FAIL: expected HTTP %s, got %s\n' "$2" "$1" >&2
    exit 1
  fi
}
payload=$(printf '{"username":"%s","password":"%s"}' "$user" "$password")
expect "$(post register "$tmp/registration" "$payload")" 201
expect "$(post login "$tmp/login" "$payload")" 200
wrong=$(printf '{"username":"%s","password":"wrong-synthetic-password"}' "$user")
unknown=$(printf '{"username":"%s","password":"%s"}' "$missing" "$password")
expect "$(post login "$tmp/wrong" "$wrong")" 401
expect "$(post login "$tmp/unknown" "$unknown")" 401
expect "$(post login "$tmp/invalid" '{"username":"bad name","password":"short"}')" 401
expect "$(post login "$tmp/malformed" '{"username":')" 400
python3 - "$tmp" "$user" <<'PY'
import json, pathlib, sys, uuid
root = pathlib.Path(sys.argv[1])
def load(name):
    return json.loads((root / name).read_text())
identity = load("login")
assert set(identity) == {"id", "username"}, identity
assert identity == load("registration")
assert identity["username"] == sys.argv[2]
uuid.UUID(identity["id"])
assert load("wrong") == load("unknown") == load("invalid") == {
    "code": "INVALID_CREDENTIALS", "message": "Invalid username or password."
}
PY
printf 'PASS: login 200, wrong/unknown/invalid credentials 401, malformed 400, public identity only\n'
