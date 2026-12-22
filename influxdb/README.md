# InfluxDB scenario with Qalipsis

This example demos you how to save, poll and search data with the plugin for InfluxDB. </br>
You will find two scenarios: 

1. _Save and poll_:  Records are saved into the database using the save step, then retrieved periodically from the same
   location and compared to the original saved record.
2. _Save and search_: Records are saved into the database using the save step, then searched with a query from the same
   location and compared to the original saved record.

## How to start the scenarios
_FYI it's better to clear your database before launching every scenario_
1. Start the container for InfluxDB from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :influxdb:runCampaignForSaveAndPoll` to see the save and poll scenario in action.
3. Execute the Gradle task `runCampaignForSaveAndSearch` with the command `gradle :influxdb:runCampaignForSaveAndSearch` to see the save and search scenario in action.

## Declarative version in YAML

[scenarios/influxdb-save-and-poll.yaml](scenarios/influxdb-save-and-poll.yaml) and
[scenarios/influxdb-save-and-search.yaml](scenarios/influxdb-save-and-search.yaml) are the same scenarios written in
YAML, named `influxdb-save-and-poll-yaml` and `influxdb-save-and-search-yaml`: same steps, load profile and
verifications, without code to compile.

Execute them with the Gradle tasks `runCampaignForSaveAndPollYaml` and `runCampaignForSaveAndSearchYaml`, which start
and stop the test environment:

```shell
./gradlew :influxdb:runCampaignForSaveAndPollYaml
./gradlew :influxdb:runCampaignForSaveAndSearchYaml
```

The tasks pass the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignore the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for InfluxDB and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/influxdb-save-and-poll.yaml --scenario-file-only
```

The scenarios read the connection to InfluxDB from the configuration properties `influxdb.url`
(`http://localhost:18086` for the poll scenario, `http://localhost:18087` for the search one), `influxdb.bucket`
(`iot`), `influxdb.org` (`qalipsis`) and `influxdb.user` (`qalipsis_user`), which you can change with
`-c influxdb.url=http://my-influxdb:8086`.

The password of the user is the secret `influxdb.password`, never written in the scenario: provide it with the
environment variable `QALIPSIS_SECRETS_INFLUXDB_PASSWORD` or the configuration property
`qalipsis.secrets.influxdb.password`. The Gradle tasks set it to the password of the test environment, unless the
environment variable is already set.
