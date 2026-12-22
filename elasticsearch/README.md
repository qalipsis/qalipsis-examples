# Elasticsearch scenario with Qalipsis

This example demos you how to save, poll and search data with the plugin for Elasticsearch. </br>
You will find two scenarios:

1. _Save and poll_:  Records are saved into the database using the save step, then retrieved periodically from the same
   location and compared to the original saved record.
2. _Save and search_: Records are saved into the database using the save step, then searched with a query from the same
   location and compared to the original saved record.

## How to start the scenarios
1. Start the container for Elasticsearch from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :elasticsearch:runCampaignForSaveAndPoll` to see the save and poll scenario in action. _FYI: It's better to clear the database before launch this scenario._
3. Execute the Gradle task `runCampaignForSaveAndSearch` with the command `gradle :elasticsearch:runCampaignForSaveAndSearch` to see the save and search scenario in action.

## Declarative version in YAML

[scenarios/elasticsearch-save-and-poll.yaml](scenarios/elasticsearch-save-and-poll.yaml) and
[scenarios/elasticsearch-save-and-search.yaml](scenarios/elasticsearch-save-and-search.yaml) are the same scenarios
written in YAML, named `elasticsearch-save-and-poll-yaml` and `elasticsearch-save-and-search-yaml`: same steps, load
profile and verifications, without code to compile.

Execute them with the Gradle tasks `runCampaignForSaveAndPollYaml` and `runCampaignForSaveAndSearchYaml`, which start
and stop the test environment:

```shell
./gradlew :elasticsearch:runCampaignForSaveAndPollYaml
./gradlew :elasticsearch:runCampaignForSaveAndSearchYaml
```

The tasks pass the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignore the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for Elasticsearch and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/elasticsearch-save-and-poll.yaml --scenario-file-only
```

The scenarios read the URL of Elasticsearch from the configuration property `elasticsearch.url`
(`http://localhost:9200` by default), which you can change with `-c elasticsearch.url=http://my-elasticsearch:9200`.
