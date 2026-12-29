FROM gcr.io/distroless/java25-debian13:nonroot@sha256:1824306a43ade0e23658a606e8b6bd4422778a5e5d437cfc7c4035dce32396ca
WORKDIR /deployments
COPY target/kingu-*-SNAPSHOT.jar kingu.jar
# Flags that the code needs. Memory and GC flags are in JDK_JAVA_OPTIONS in the chart.
ENTRYPOINT [ "java", "--enable-native-access=ALL-UNNAMED", "--sun-misc-unsafe-memory-access=allow", "--add-opens=java.base/java.lang=ALL-UNNAMED", "-jar", "kingu.jar" ]
