---
name: gradle-management
description: "Modifies build configuration files, resolves third-party mod dependencies (like JEI), configures runtime mapping sets, and runs compilation verification tasks using the local gradlew wrapper."
---
# Execution Protocols
* **Wrapper Enforcement:** Always invoke commands using the local project directory wrapper `./gradlew`. Never call a globally installed gradle binary.
* **Java Home Isolation:** You must append the local portable JDK path variable (`JAVA_HOME=./.jdk/[active-version]`) to the front of every terminal execution string.
* **Targeted Verification:** Run `./gradlew compileJava` immediately after any edit to `build.gradle` or `gradle.properties` to ensure dependencies resolve cleanly before declaring the task complete.
