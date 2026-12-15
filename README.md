# Matee ruleset

KtLint rules for Kotlin and Compose. See [Rules](RULES.md) for descriptions and examples.

## Gradle

Requires KtLint 2.0.0 or later.

```kotlin
// settings.gradle.kts
dependencyResolutionManagement {
    repositories {
        maven("https://raw.githubusercontent.com/MateeDevs/matee-ruleset/maven")
    }
}
```

```kotlin
// build.gradle.kts
dependencies {
    ktlintRuleset("cz.matee:matee-ruleset:0.2.0")
}
```

```editorconfig
[*.{kt,kts}]
ktlint_matee = enabled
ktlint_standard_multiline-expression-wrapping = disabled
ktlint_standard_chain-method-continuation = disabled
```

## IDE

Download the JAR from [Releases](https://github.com/MateeDevs/matee-ruleset/releases) and add it in **Settings > Tools > KtLint > Custom ruleset JARs**.

## Build

JDK 21:

```sh
./gradlew jar ktlintCheck
```

Push a `v<version>` tag matching `gradle/libs.versions.toml` to publish.
