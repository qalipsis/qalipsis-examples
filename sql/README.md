# SQL scenario with Qalipsis

This example demos you how to save, poll and search data with the plugin for SQL. </br>
You will find two scenarios:

1. _Save and poll_:  Records are saved into the database using the save step, then retrieved periodically from the same
   location and compared to the original saved record.
2. _Save and search_: Records are saved into the database using the save step, then searched with a query from the same
   location and compared to the original saved record.

## How to start the scenarios

1. Start the container for PostgreSQL and OracleDB from the `docker-compose.yml` with the command `docker-compose up`
   next to this README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :sql:runCampaignForSaveAndPoll` to see
   the save and poll scenario in action.
3. Execute the Gradle task `runCampaignForSaveAndSearch` with the command `gradle :sql:runCampaignForSaveAndSearch` to
   see the save and search scenario in action.

## Declarative version in YAML

The folder [scenarios](scenarios) contains the same scenarios written in YAML, without code to compile: same steps,
load profile and verifications.

| Scenario                   | Database   | File                                                                 | Gradle task                       |
|----------------------------|------------|----------------------------------------------------------------------|-----------------------------------|
| `sql-save-and-poll-yaml`   | PostgreSQL | [scenarios/sql-save-and-poll.yaml](scenarios/sql-save-and-poll.yaml)     | `runCampaignForSaveAndPollYaml`   |
| `sql-save-and-search-yaml` | Oracle     | [scenarios/sql-save-and-search.yaml](scenarios/sql-save-and-search.yaml) | `runCampaignForSaveAndSearchYaml` |

Execute them with their Gradle task, which starts and stops the test environment:

```shell
./gradlew :sql:runCampaignForSaveAndPollYaml
./gradlew :sql:runCampaignForSaveAndSearchYaml
```

The tasks pass the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignore the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for SQL and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/sql-save-and-poll.yaml --scenario-file-only
```

The scenarios read the connection to the database from the following configuration properties, which you can change
with `-c`, for example `-c sql.postgresql.host=my-database`:

| Property                                                                     | Default value                           |
|------------------------------------------------------------------------------|-----------------------------------------|
| `sql.postgresql.host`, `sql.postgresql.port`                                 | `localhost`, `15432`                    |
| `sql.postgresql.database`, `sql.postgresql.username`                         | `postgres`, `postgres`                  |
| `sql.oracle.host`, `sql.oracle.port`, `sql.oracle.database`, `sql.oracle.username` | `localhost`, `11521`, `IOT`, `test` |

The passwords are secrets, which are not written in the files: `sql.postgresql.password` and `sql.oracle.password`.
Provide them with the environment variables `QALIPSIS_SECRETS_SQL_POSTGRESQL_PASSWORD` and
`QALIPSIS_SECRETS_SQL_ORACLE_PASSWORD`, or with `-c qalipsis.secrets.sql.postgresql.password=...`. The Gradle tasks set
them to the passwords of the test environment when the variables are not set.
