# Mongodb scenario with Qalipsis

This example demos you how to save, poll and search data with the mongoDB plugin. You will find two scenarios:

1. _Save and poll_:  Records are saved into the database using the save step, then retrieved periodically from the same
   location and compared to the original saved record.
2. _Save and search_: Records are saved into the database using the save step, then searched with a query from the same
   location and compared to the original saved record.

## How to start the scenarios

_FYI remember to clean the database after every scenario execution to avoid duplication of data in database that can
make the scenario failed._

1. Start the container for MongoDB from the `docker-compose.yml` with the command `docker-compose up` next to this
   README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :mongodb:runCampaignForSaveAndPoll` to
   see the save and poll scenario in action.
3. Execute the Gradle task `runCampaignForSaveAndSearch` with the command `gradle :mongodb:runCampaignForSaveAndSearch`
   to see the save and search scenario in action.

## Declarative version in YAML

[scenarios/mongodb-save-and-poll.yaml](scenarios/mongodb-save-and-poll.yaml) and
[scenarios/mongodb-save-and-search.yaml](scenarios/mongodb-save-and-search.yaml) are the same scenarios written in
YAML, named `mongodb-save-and-poll-yaml` and `mongodb-save-and-search-yaml`: same steps, load profile and
verifications, without code to compile.

Execute them with the Gradle tasks `runCampaignForSaveAndPollYaml` and `runCampaignForSaveAndSearchYaml`, which start
and stop the test environment:

```shell
./gradlew :mongodb:runCampaignForSaveAndPollYaml
./gradlew :mongodb:runCampaignForSaveAndSearchYaml
```

The tasks pass the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignore the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for MongoDB and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/mongodb-save-and-poll.yaml --scenario-file-only
```

The scenarios read the connection to MongoDB from the configuration properties `mongodb.url`
(`mongodb://localhost:27017` by default), `mongodb.username` (`admin`) and `mongodb.database` (`iot`), which you can
change with `-c mongodb.url=mongodb://my-mongodb:27017`.

The password of the user is the secret `mongodb.password`, never written in the scenario: provide it with the
environment variable `QALIPSIS_SECRETS_MONGODB_PASSWORD` or the configuration property
`qalipsis.secrets.mongodb.password`. The Gradle tasks set it to the password of the test environment, unless the
environment variable is already set.
