# MQTT scenario with Qalipsis

This example demos you how to produce and consume data with the plugin for netty. </br>
The producer sends BatteryState data on a topic and the consumer read it periodically then compared to the original send data.

## How to start the scenario
1. Start the container for MQTT from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForProduceAndConsume` with the command `gradle :mqtt:runCampaignForProduceAndConsume` to see the produce and consume scenario in action.

## Declarative version in YAML

[scenarios/mqtt-produce-and-consume.yaml](scenarios/mqtt-produce-and-consume.yaml) is the same scenario written in
YAML, named `mqtt-produce-and-consume-yaml`: same steps, load profile and verifications, without code to compile.

Execute it with the Gradle task `runCampaignForProduceAndConsumeYaml`, which starts and stops the test environment:

```shell
./gradlew :netty-mqtt:runCampaignForProduceAndConsumeYaml
```

The task passes the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignores the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for Netty and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/mqtt-produce-and-consume.yaml --scenario-file-only
```

The scenario reads the address of the MQTT broker from the configuration properties `mqtt.host` (`localhost` by
default) and `mqtt.port` (`11883` by default), which you can change with `-c mqtt.host=my-broker -c mqtt.port=1883`.
