
# Java Calculator Application using Gradle

A simple console-based Java Calculator developed as part of the CodeAlpha Internship Task.

## Project Overview

This project demonstrates Java application development using Gradle, dependency management, automated testing with JUnit 5, JAR packaging, and Continuous Integration using GitHub Actions.

## Features

- Addition
- Subtraction
- Multiplication
- Division
- Division-by-zero validation
- Console-based user interaction
- Automated unit testing

## Technologies Used

- Java 21
- Gradle 9.9.3
- JUnit 5
- Git and GitHub
- GitHub Actions

## Project Structure

```text
CodeAlpha_JavaGradle/
├── .github/
│   └── workflows/
│       └── gradle.yml
├── app/
│   ├── build.gradle
│   └── src/
│       ├── main/java/org/example/
│       │   ├── App.java
│       │   └── Calculator.java
│       └── test/java/org/example/
│           └── AppTest.java
├── gradle/
│   └── wrapper/
├── gradlew
├── gradlew.bat
├── settings.gradle
└── README.md
```

## How to Run

Clone the repository:

```bash
git clone https://github.com/Hrithick-VS/CodeAlpha_JavaGradle.git
```

Navigate into the project:

```bash
cd CodeAlpha_JavaGradle
```

Run the application:

```bash
./gradlew :app:run
```

On Windows PowerShell:

```powershell
.\gradlew.bat :app:run
```

## Run Automated Tests

```powershell
.\gradlew.bat :app:test
```

## Build the Application

```powershell
.\gradlew.bat :app:build
```

The generated JAR file is available in:

`app/build/libs/`

Run the JAR:

```bash
java -jar app/build/libs/app.jar
```

## Continuous Integration

This project uses GitHub Actions to automatically:

- Set up Java 21
- Build the Gradle project
- Execute automated tests

The workflow runs whenever code is pushed or a pull request is created for the master branch.

## Internship

Developed as part of the CodeAlpha Java Application using Gradle Internship Task.

## Author

Hrithick V S

GitHub: https://github.com/Hrithick-VS
