# RecipeBookApp

An Android application for managing culinary recipes, written in Java and backed by Firebase for cloud-based data storage and synchronization.

## Overview

RecipeBookApp is a mobile application built for Android devices. It allows users to store, browse, and manage recipes, with data persisted and synchronized via Firebase. The project was developed in Android Studio using Gradle with Kotlin DSL for build configuration. Architecture documentation is included in the form of UML diagrams created in Visual Paradigm.

## Technologies

| Technology            | Version / Notes                       |
|-----------------------|---------------------------------------|
| Java                  | Primary language                      |
| Android Studio        | Development environment               |
| Firebase              | Cloud database backend                |
| Gradle (Kotlin DSL)   | Build system (`build.gradle.kts`)     |
| Android Gradle Plugin | 8.2.0                                 |
| Google Services       | 4.4.0                                 |
| Visual Paradigm       | UML design and architecture diagrams  |

## Project Structure

```
RecipeBookApp/
├── app/                     # Main application module (Java source, resources, manifest)
├── gradle/wrapper/          # Gradle Wrapper binaries
├── vpproject/               # Visual Paradigm UML project files
├── RecipeBookApp.vpdm       # Visual Paradigm project file
├── build.gradle.kts         # Top-level Gradle build configuration
├── settings.gradle.kts      # Project and module settings
├── gradle.properties        # Gradle properties
├── gradlew                  # Gradle Wrapper script (Linux / macOS)
└── gradlew.bat              # Gradle Wrapper script (Windows)
```

## Getting Started

### Prerequisites

- Android Studio (latest stable release recommended)
- Java JDK 11 or higher
- A Firebase account

### Firebase Setup

1. Go to the [Firebase Console](https://console.firebase.google.com/) and create a new project.
2. Register an Android app within the project.
3. Download the generated `google-services.json` configuration file.
4. Place `google-services.json` inside the `app/` directory.

### Build and Run

1. Clone the repository:

   ```bash
   git clone https://github.com/rp-wsb/RecipeBookApp.git
   ```

2. Open the project in Android Studio.

3. Add `google-services.json` to the `app/` directory (see Firebase Setup above).

4. Let Android Studio sync Gradle — click **Sync Now** if prompted.

5. Select a device or emulator and click **Run**.

## Gradle Configuration

The project uses Kotlin DSL throughout. The top-level build file declares the Android and Google Services plugins without applying them at the root level:

```kotlin
// build.gradle.kts
buildscript {
    dependencies {
        classpath("com.google.gms:google-services:4.4.0")
    }
}

plugins {
    id("com.android.application") version "8.2.0" apply false
    id("com.google.gms.google-services") version "4.4.0" apply false
}
```

Repositories are managed centrally in `settings.gradle.kts` using `dependencyResolutionManagement`:

```kotlin
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
```

## Architecture Documentation

The repository includes UML diagrams created with **Visual Paradigm**. The `.vpdm` project file and the `vpproject/` directory contain the full design model — class diagrams, use cases, or other design artifacts documenting the structure of the application.

## Requirements

- Android 6.0 (API level 23) or higher
- Internet connection required (Firebase backend)
