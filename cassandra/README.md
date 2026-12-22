# Apache Cassandra scenario with Qalipsis

This example demos you how to save, poll and search data with the plugin for Apache Cassandra. </br>
You will find two scenarios: 

1. _Save and poll_:  Records are saved into the database using the save step, then retrieved periodically from the same
   location and compared to the original saved record.
2. _Save and search_: Records are saved into the database using the save step, then searched with a query from the same
   location and compared to the original saved record.

## How to start the scenarios
1. Start the container for Apache Cassandra from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :cassandra:runCampaignForSaveAndPoll` to see the save and poll scenario in action.
3. Execute the Gradle task `runCampaignForSaveAndSearch` with the command `gradle :cassandra:runCampaignForSaveAndSearch` to see the save and search scenario in action.

## Declarative version in YAML

[scenarios/cassandra-save-and-poll.yaml](scenarios/cassandra-save-and-poll.yaml) and
[scenarios/cassandra-save-and-search.yaml](scenarios/cassandra-save-and-search.yaml) are the same scenarios written in
YAML, named `cassandra-save-and-poll-yaml` and `cassandra-save-and-search-yaml`: same steps, load profile and
verifications, without code to compile.

Execute them with the Gradle tasks `runCampaignForSaveAndPollYaml` and `runCampaignForSaveAndSearchYaml`, which start
and stop the test environment:

```shell
./gradlew :cassandra:runCampaignForSaveAndPollYaml
./gradlew :cassandra:runCampaignForSaveAndSearchYaml
```

The tasks pass the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignore the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for Apache Cassandra and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/cassandra-save-and-poll.yaml --scenario-file-only
```

The scenarios read the connection to Cassandra from the following configuration properties, which you can change with
`-c`, for example `-c cassandra.servers=my-cassandra:9042`:

| Property               | Default          | Description                                 |
|------------------------|------------------|---------------------------------------------|
| `cassandra.servers`    | `localhost:9042` | Address of the Cassandra server             |
| `cassandra.keyspace`   | `iot`            | Keyspace containing the table batteryState  |
| `cassandra.datacenter` | `datacenter1`    | Name of the local datacenter of Cassandra   |
