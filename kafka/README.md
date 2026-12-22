# Apache Kafka scenario with Qalipsis

This example demos you how to produce and consume data with the plugin for Apache Kafka. </br>
The producer sends BatteryState data on a topic and the consumer read it periodically then compared to the original send data.

## How to start the scenario
1. Start the container for Apache Kafka from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForProduceAndConsume` with the command `gradle :kafka:runCampaignForProduceAndConsume` to see the produce and consume scenario in action.

## Declarative version in YAML

[scenarios/kafka-produce-and-consume.yaml](scenarios/kafka-produce-and-consume.yaml) is the same scenario written in
YAML, named `kafka-produce-and-consume-yaml`: same steps, load profile and verifications, without code to compile.

Execute it with the Gradle task `runCampaignForProduceAndConsumeYaml`, which starts and stops the test environment:

```shell
./gradlew :kafka:runCampaignForProduceAndConsumeYaml
```

The task passes the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignores the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for Apache Kafka and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/kafka-produce-and-consume.yaml --scenario-file-only
```

The scenario reads the address of Kafka from the configuration property `kafka.bootstrap` (`localhost:19092` by
default), which you can change with `-c kafka.bootstrap=my-kafka:9092`.
