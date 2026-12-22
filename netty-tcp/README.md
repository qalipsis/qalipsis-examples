# TCP scenario with QALIPSIS

This example demos you how to exchange data with a TCP server with the plugin for Netty: the scenario `tcp-echo` of
[TcpEchoScenario.kt](src/main/kotlin/TcpEchoScenario.kt) opens a TCP connection to an echo server for each minion,
sends a message, then sends the echoed response 10 times over the same connection with `tcpWith`, verifies the
connection and response times, and closes the connection with `closeTcp`.

## How to start the scenario

Execute the Gradle task `runCampaignForTcpEcho`, which starts and stops the echo server of the `docker-compose.yml`:

```shell
./gradlew :netty-tcp:runCampaignForTcpEcho
```

## Declarative version in YAML

[scenarios/tcp-echo.yaml](scenarios/tcp-echo.yaml) is the same scenario written in YAML, named `tcp-echo-yaml`: same
steps, load profile and verifications, without code to compile.

Execute it with the Gradle task `runCampaignForTcpEchoYaml`, which starts and stops the test environment:

```shell
./gradlew :netty-tcp:runCampaignForTcpEchoYaml
```

The task passes the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignores the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugin for
Netty:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/tcp-echo.yaml --scenario-file-only
```

The scenario reads the address of the echo server from the configuration properties `tcp.host` (`localhost` by
default) and `tcp.port` (`2701` by default), which you can change with `-c tcp.host=my-echo-server -c tcp.port=7`.
