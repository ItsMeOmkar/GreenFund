FROM tomcat:9.0-jdk8-temurin

ENV CATALINA_HOME=/usr/local/tomcat
ENV APP_DIR=/usr/local/tomcat/webapps/ROOT
ENV APP_DATA_DIR=/app/data

COPY WebContent/ /usr/local/tomcat/webapps/ROOT/
COPY src/ /tmp/product-application-src/
COPY docker-entrypoint.sh /usr/local/tomcat/bin/product-application-entrypoint.sh

RUN set -eux; \
    mkdir -p "$APP_DIR/WEB-INF/classes"; \
    mkdir -p "$APP_DATA_DIR"; \
    find /tmp/product-application-src -name '*.java' -print > /tmp/sources.txt; \
    javac -encoding UTF-8 -source 8 -target 8 \
      -cp "$CATALINA_HOME/lib/*:$APP_DIR/WEB-INF/lib/*" \
      -d "$APP_DIR/WEB-INF/classes" @/tmp/sources.txt; \
    rm -rf /tmp/product-application-src /tmp/sources.txt; \
    chmod +x "$CATALINA_HOME/bin/product-application-entrypoint.sh"; \
    chown -R 10001:0 "$CATALINA_HOME" "$APP_DATA_DIR"

USER 10001:0

EXPOSE 8080
ENTRYPOINT ["/usr/local/tomcat/bin/product-application-entrypoint.sh"]
