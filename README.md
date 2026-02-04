# Demo Project

This repository contains an Android app and a reusable library module published via JitPack.

## Modules
- `app`: Sample Android app
- `demo-module`: Reusable Android library module

## Requirements
- Android Studio (recent version)
- JDK 17 (recommended)
- Android Gradle Plugin compatible with your project

## Setup
1. Clone the repo
2. Open in Android Studio
3. Sync Gradle

## Local Usage (inside this repo)
The app already depends on the module via:

```kotlin
dependencies {
    implementation(project(":demo-module"))
}
```

## Publish With JitPack
### 1) Make the repo public on GitHub
JitPack only builds public repos for free.

### 2) Add publishing config to `demo-module/build.gradle.kts`
```kotlin
plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id("maven-publish")
}

publishing {
    publications {
        create<MavenPublication>("release") {
            afterEvaluate {
                from(components["release"])
            }
            groupId = "com.github.<YourGitHubUser>"
            artifactId = "demo-module"
            version = "1.0.0"
        }
    }
}
```

### 3) Push and tag
```bash
git add .
git commit -m "Publish demo-module"
git tag 1.0.0
git push origin main --tags
```

### 4) Build on JitPack
1. Go to JitPack and paste your repo URL
2. Choose the tag `1.0.0` and click **Get it**

## Consume In Another App
Add JitPack repo in `settings.gradle.kts`:

```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}
```

Add dependency in `app/build.gradle.kts`:

```kotlin
dependencies {
    implementation("com.github.<YourGitHubUser>:demo-module:1.0.0")
}
```

## Example Usage
```kotlin
import com.vikas.demo_module.DemoUtils

val total = DemoUtils.sum(2, 3)
DemoUtils.showToast(this, "Hello from module")
```

## License
Add a license file if you plan to publish.
