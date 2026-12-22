# Redis scenario with Qalipsis

This example demos you how to save, poll, produce and consume data with the Redis plugin. <br/>
You will find two scenarios:

1. _Save and poll_: Records are saved into the database with a key using the save step, then retrieved periodically from
   the same
   key and compared to the original saved record.
2. _Produce and Consume_: The producer sends BatteryState with a specific key and the consumer read it periodically
   from the same key then compared to the original sent data.

## How to start the scenarios

1. Start the container for Redis from the `docker-compose.yml` with the command `docker-compose up` next to this
   README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :redis:runCampaignForSaveAndPoll` to see
   the save and poll scenario in action.
3. Execute the Gradle task `runCampaignForProduceAndConsume` with the command `gradle :redis:runCampaignForProduceAndConsume`
   to see the produce and consume scenario in action.

## Declarative version in YAML

The folder [scenarios](scenarios) contains the same scenarios written in YAML, without code to compile: same steps,
load profile and verifications.

| Scenario                         | File                                                                             | Gradle task                           |
|----------------------------------|----------------------------------------------------------------------------------|---------------------------------------|
| `redis-save-and-poll-yaml`       | [scenarios/redis-save-and-poll.yaml](scenarios/redis-save-and-poll.yaml)             | `runCampaignForSaveAndPollYaml`       |
| `redis-produce-and-consume-yaml` | [scenarios/redis-produce-and-consume.yaml](scenarios/redis-produce-and-consume.yaml) | `runCampaignForProduceAndConsumeYaml` |

Execute them with their Gradle task, which starts and stops the test environment:

```shell
./gradlew :redis:runCampaignForSaveAndPollYaml
./gradlew :redis:runCampaignForProduceAndConsumeYaml
```

The tasks pass the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignore the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for Redis Lettuce and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/redis-save-and-poll.yaml --scenario-file-only
```

The scenarios read the address of Redis from the configuration property `redis.node` (`localhost:6379` by default) and
the index of the database from `redis.database` (`0` by default), which you can change with
`-c redis.node=my-redis:6379 -c redis.database=1`.
