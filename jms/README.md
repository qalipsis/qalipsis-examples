# JMS scenario with Qalipsis

This example demos you how to produce and consume data with the plugin for JMS. </br>
The producer sends BatteryState data on a destination and the consumer read it periodically from a queue then compared to the original send data.

## How to start the scenario
1. Start the container for JMS from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForProduceAndConsume` with the command `gradle :jms:runCampaignForProduceAndConsume` to see the produce and consume scenario in action.

## Declarative version in YAML

[scenarios/jms-produce-and-consume.yaml](scenarios/jms-produce-and-consume.yaml) is the same scenario written in YAML,
named `jms-produce-and-consume-yaml`: same steps, load profile and verifications, without code to compile.

Execute it with the Gradle task `runCampaignForProduceAndConsumeYaml`, which starts and stops the test environment:

```shell
./gradlew :jms:runCampaignForProduceAndConsumeYaml
```

The task passes the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignores the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for JMS and Jackson, and the client library of ActiveMQ used by the connection provider `activemq`: either the JMS plugin
bundling the client libraries (`io.qalipsis.plugin:qalipsis-plugin-jms-bundle`, as this project does), or the JMS plugin
with `org.apache.activemq:activemq-client`:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/jms-produce-and-consume.yaml --scenario-file-only
```

The scenario reads the URL of the broker from the configuration property `jms.url` (`tcp://localhost:61616` by
default), which you can change with `-c jms.url=tcp://my-broker:61616`.
