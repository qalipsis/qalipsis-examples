# RabbitMQ scenario with Qalipsis

This example demos you how to produce and consume data with the plugin for RabbitMQ. </br>
The producer sends BatteryState data on an exchange and the consumer read it periodically from a queue then compared to the original send data.

## How to start the scenario
1. Start the container for RabbitMQ from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForProduceAndConsume` with the command `gradle :rabbitmq:runCampaignForProduceAndConsume` to see the produce and consume scenario in action.

## Declarative version in YAML

[scenarios/rabbitmq-produce-and-consume.yaml](scenarios/rabbitmq-produce-and-consume.yaml) is the same scenario written
in YAML, named `rabbitmq-produce-and-consume-yaml`: same steps, load profile and verifications, without code to compile.

Execute it with the Gradle task `runCampaignForProduceAndConsumeYaml`, which starts and stops the test environment:

```shell
./gradlew :rabbitmq:runCampaignForProduceAndConsumeYaml
```

The task passes the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignores the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for RabbitMQ and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/rabbitmq-produce-and-consume.yaml --scenario-file-only
```

Unlike the Kotlin scenario, the YAML file cannot declare the exchange and the queue `battery_state`: the service
`topology` of `docker-compose.yml` declares them, with their binding, when the test environment starts. Create them
in your broker before running the scenario elsewhere.

The scenario reads the connection to RabbitMQ from the configuration properties `rabbitmq.host` (`localhost` by
default), `rabbitmq.port` (`5672`) and `rabbitmq.username` (`qalipsis`), which you can change with
`-c rabbitmq.host=my-rabbitmq`. The password is the secret `rabbitmq.password`, which is not written in the file:
provide it with the environment variable `QALIPSIS_SECRETS_RABBITMQ_PASSWORD`, or with
`-c qalipsis.secrets.rabbitmq.password=...`. The Gradle task sets it to the password of the test environment when the
variable is not set.
