FROM gcr.io/distroless/java25-debian13:nonroot@sha256:1824306a43ade0e23658a606e8b6bd4422778a5e5d437cfc7c4035dce32396ca
WORKDIR /deployments
COPY target/kingu-*-SNAPSHOT.jar kingu.jar
ENTRYPOINT [ "java", "-Xss1024m", "-Xmx7g", "-Dspring.config.location=/etc/application-config/application.properties", "-Dfile.encoding=UTF-8", "--add-opens=java.base/java.lang=ALL-UNNAMED", "-jar", "kingu.jar" ]
