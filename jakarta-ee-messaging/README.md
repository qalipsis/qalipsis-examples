# Jakarta scenario with Qalipsis

This example demos you how to save, poll and search data with the plugin for Jakarta. </br>
You will find the scenarios: 

1. _Produce and consume from queue_:  Records are produced to the queue, then consumed periodically from the same queue
   and compared to the original saved record.
2. _Produce and consume from topic_:  Records are produced to the topic, then consumed periodically from the same topic
   and compared to the original saved record.

## How to start the scenario
1. Start the container for Jakarta from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForProduceAndConsumeFromQueue` with the command `gradle :jakarta-ee-messaging:runCampaignForProduceAndConsumeFromQueue` to see the produce and consume scenario in action.
3. Execute the Gradle task `runCampaignForProduceAndConsumeFromTopic` with the command `gradle :jakarta-ee-messaging:runCampaignForProduceAndConsumeFromTopic` to see the produce and consume scenario in action.

## Declarative version in YAML

[scenarios/jakarta-produce-and-consume-from-queue.yaml](scenarios/jakarta-produce-and-consume-from-queue.yaml) and
[scenarios/jakarta-produce-and-consume-from-topic.yaml](scenarios/jakarta-produce-and-consume-from-topic.yaml) are the
same scenarios written in YAML, named `jakarta-produce-and-consume-from-queue-yaml` and
`jakarta-produce-and-consume-from-topic-yaml`: same steps, load profile and verifications, without code to compile.

Execute them with the Gradle tasks `runCampaignForProduceAndConsumeFromQueueYaml` and
`runCampaignForProduceAndConsumeFromTopicYaml`, which start and stop the test environment:

```shell
./gradlew :jakarta-ee-messaging:runCampaignForProduceAndConsumeFromQueueYaml
./gradlew :jakarta-ee-messaging:runCampaignForProduceAndConsumeFromTopicYaml
```

The tasks pass the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignore the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for Jakarta EE Messaging and Jackson, and the client library of ActiveMQ Artemis
(`org.apache.activemq:artemis-jakarta-client`), used by the connection provider `artemis`:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/jakarta-produce-and-consume-from-queue.yaml --scenario-file-only
```

The scenarios read the URL of the broker from the configuration property `jakarta.url` (`tcp://localhost:61616` by
default) and the user from `jakarta.username` (`qalipsis_user` by default), which you can change with
`-c jakarta.url=tcp://my-broker:61616 -c jakarta.username=my-user`.

The password of the user is the secret `jakarta.password`, never written in the scenarios. Provide it with the
environment variable `QALIPSIS_SECRETS_JAKARTA_PASSWORD` or the configuration property
`qalipsis.secrets.jakarta.password`. The Gradle tasks use the password of the test environment when the variable is not
set.
