# Hello World scenario with QALIPSIS

This example is the simplest scenario: each minion creates a greeting, converts it to upper case, then logs it twice,
with the time elapsed since its start. It does not need any test environment.

## How to start the scenario

Execute the Gradle task `runCampaignForHelloWorld`:

```shell
./gradlew :hello-world:runCampaignForHelloWorld
```

## Declarative version in YAML

[scenarios/hello-world.yaml](scenarios/hello-world.yaml) is the same scenario written in YAML, named
`hello-world-yaml`: same steps and load profile, without code to compile.

Execute it with the Gradle task `runCampaignForHelloWorldYaml`:

```shell
./gradlew :hello-world:runCampaignForHelloWorldYaml
```

The task passes the file to QALIPSIS with the option `--scenario-file` (or `-f`), and ignores the scenarios compiled in
the project with `--scenario-file-only`. You can do the same with any executable of QALIPSIS:

```shell
java -jar my-qalipsis.jar --autostart --scenario-file scenarios/hello-world.yaml --scenario-file-only
```

The messages are logged with the level `DEBUG`: set `-c logging.level.io.qalipsis.scenario=DEBUG` to display them.
