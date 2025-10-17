#!/bin/bash
set -e
for f in /docker-entrypoint-initdb.d/*.sql; do
  echo "Exécution de $f..."
  psql -U "$POSTGRES_USER" -d "$POSTGRES_DB" -f "$f"
done
exec docker-entrypoint.sh postgres
