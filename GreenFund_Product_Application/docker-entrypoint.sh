#!/bin/sh
set -eu

PORT="${PORT:-8080}"
SERVER_XML="$CATALINA_HOME/conf/server.xml"

sed -i "s/port=\"8080\"/port=\"$PORT\"/" "$SERVER_XML"
exec "$CATALINA_HOME/bin/catalina.sh" run
