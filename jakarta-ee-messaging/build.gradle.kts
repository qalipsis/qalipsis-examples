/*
 * Copyright 2022 AERIS IT Solutions GmbH
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express
 * or implied. See the License for the specific language governing
 * permissions and limitations under the License.
 */

import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import io.qalipsis.gradle.bootstrap.tasks.RunQalipsis

plugins {
    id("io.qalipsis.bootstrap")
    id("com.github.johnrengelman.shadow") version "7.1.1"
}

description = "Jakarta EE Messaging demo. Show how to produce and consume"

qalipsis {
    plugins {
        jakartaMessaging()
        jackson()
    }
}

dependencies {
    implementation("org.apache.activemq:artemis-jakarta-client:2.+")
    implementation("io.kotest:kotest-assertions-core:5.4.2")
}

tasks {
    create("runCampaignForProduceAndConsumeFromQueue", RunQalipsis::class.java) {
        scenarios("jakarta-produce-and-consume-from-queue")
    }
    create("runCampaignForProduceAndConsumeFromTopic", RunQalipsis::class.java) {
        scenarios("jakarta-produce-and-consume-from-topic")
    }

    // Declarative versions of the scenarios, loaded from their YAML files instead of the compiled classes.
    create("runCampaignForProduceAndConsumeFromQueueYaml", RunQalipsis::class.java) {
        scenarios("jakarta-produce-and-consume-from-queue-yaml")
        args("--scenario-file", "scenarios/jakarta-produce-and-consume-from-queue.yaml", "--scenario-file-only")
    }
    create("runCampaignForProduceAndConsumeFromTopicYaml", RunQalipsis::class.java) {
        scenarios("jakarta-produce-and-consume-from-topic-yaml")
        args("--scenario-file", "scenarios/jakarta-produce-and-consume-from-topic.yaml", "--scenario-file-only")
    }

    withType<RunQalipsis> {
        // Password of the broker of the test environment, see docker-compose.yml.
        environment("QALIPSIS_SECRETS_JAKARTA_PASSWORD", System.getenv("QALIPSIS_SECRETS_JAKARTA_PASSWORD") ?: "qalipsis_password")
        configuration(
            "report.export.console.enabled" to "true",
            "report.export.junit.enabled" to "true",
            "report.export.junit.folder" to project.layout.buildDirectory.dir("test-results").get().asFile.path
        )
    }

    named("check") {
        dependsOn(
            "runCampaignForProduceAndConsumeFromQueue",
            "runCampaignForProduceAndConsumeFromTopic",
            "runCampaignForProduceAndConsumeFromQueueYaml",
            "runCampaignForProduceAndConsumeFromTopicYaml"
        )
    }
}

/** Beginning of the configuration for the shadow plugin. **/
tasks {
    withType<ShadowJar> {
        isZip64 = true
    }
}

application {
    mainClass.set("io.qalipsis.runtime.Qalipsis")
    this.ext["workingDir"] = projectDir
}

val shadowJarName = "examples-${project.name}-${project.version}-qalipsis.jar"
/** End of the configuration for the shadow plugin. **/

/** Start of the configuration to set up the testing environment **/
tasks {
    withType<RunQalipsis> {
        dependsOn("dockerComposeUp")
        finalizedBy("dockerComposeDown")
    }
}
/** End of the configuration to set up the testing environment **/