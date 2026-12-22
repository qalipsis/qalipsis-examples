1. Start the container for graphite from the `docker-compose.yml` with the command `docker-compose up` next to this README file
2. Execute the Gradle task `runCampaignForSaveAndPoll` with the command `gradle :graphite:runCampaignForSaveAndPoll` to see the save and poll scenario in action.


## Declarative version in YAML

[scenarios/graphite-save-and-poll.yaml](scenarios/graphite-save-and-poll.yaml) is the same scenario written in YAML,
named `graphite-save-and-poll-yaml`: same steps, load profile and verifications, without code to compile.

Execute it with the Gradle task `runCampaignForSaveAndPollYaml`, which starts and stops the test environment:

```shell
./gradlew :graphite:runCampaignForSaveAndPollYaml
```

The task passes the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignores the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS containing the plugins
for Graphite and Jackson:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/graphite-save-and-poll.yaml --scenario-file-only
```

The scenario reads the connection to Graphite from the following configuration properties, which you can change with
`-c`, for example `-c graphite.url=http://my-graphite/render`:

| Property        | Default                        | Description                                       |
|-----------------|--------------------------------|---------------------------------------------------|
| `graphite.host` | `localhost`                    | Host of the Carbon plaintext receiver of Graphite |
| `graphite.port` | `2003`                         | Port of the Carbon plaintext receiver of Graphite |
| `graphite.url`  | `http://localhost:8090/render` | URL of the render API of Graphite                 |
