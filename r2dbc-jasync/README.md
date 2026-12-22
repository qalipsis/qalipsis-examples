# R2dbc-Jasync scenario with Qalipsis

This example demos you how to save, poll and search data with the plugin for R2dbc-Jasync. </br>
You will find two scenarios:

1. _Save and poll_:  Records are saved into the database using the save step, then retrieved periodically from the same
   location and compared to the original saved record.
2. _Save and search_: Records are saved into the database using the save step, then searched with a query from the same
   location and compared to the original saved record.

## How to start the scenarios
1. Start the container for PostgreSQL and MariaDB from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :r2dbc-jasync:runCampaignForSaveAndPoll` to see the save and poll scenario in action.
3. Execute the Gradle task `runCampaignForSaveAndSearch` with the command `gradle :r2dbc-jasync:runCampaignForSaveAndSearch` to see the save and search scenario in action.

## Declarative version in YAML

This example has no YAML version: the steps of the R2DBC jasync plugin are not available in the declarative scenarios. The [sql](../sql) example saves and polls records in PostgreSQL with a YAML version. See the [README of the repository](../README.md#declarative-scenarios-in-yaml)
for the examples having one.
