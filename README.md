# Luxury Car Rental Management System

## Project Overview

This project is a Kotlin console application developed for my Software Development Tools module at SETU.

The purpose of the application is to allow a luxury car rental company to manage its cars, customers and rental bookings in one system. Users can manage records, search for cars within their budget, view rental history and generate reports based on rental activity.

## Application Features

### Car Management
- Add new cars.
- List all available cars.
- Find cars by ID.
- Update car details.
- Delete cars.
- Search cars by brand.
- Filter cars by daily rental price.

### Customer Management
- Add new customers.
- List all customers.
- Find customers by ID.
- Update customer details.
- Delete customers.

### Rental Management
- Create rental bookings.
- View existing rentals.
- Find rentals by ID.
- Update rental duration.
- Automatically calculate rental costs.
- Cancel rental bookings.

### Reports
- Customer rental history.
- Total booked rental revenue.
- Most frequently rented car.

### Data Persistence
- Support for JSON and XML serialization.
- Save and load application data.
- Preserve relationships between cars and customers.
- Prevent duplicate IDs after loading saved data.

## Many-to-Many Relationship

The application uses a many-to-many relationship between
cars and customers. A customer can rent multiple cars,
and a car can be rented by multiple customers over time.

The Rental model connects these two entities using
carId and customerId. Each rental also stores the
rental duration and total rental cost.

The application prevents cars and customers from being
deleted through the console menu when they have existing
rental bookings.

## Application Architecture

The application is separated into different packages
to make the code easier to maintain, understand and test.

| Package | Responsibility |
|---|---|
| models | Stores the Car, Customer and Rental data classes |
| services | Handles application logic and data management |
| persistence | Handles XML and JSON serialization |
| Main.kt | Handles the console menu and user interaction |

The application follows the Single Responsibility
Principle by separating user interaction, business logic
and data storage.

The Strategy Pattern is used for persistence.
Both JSONSerializer and XMLSerializer implement the
Serializer interface, allowing the serialization format
to be changed without rewriting the service classes.

## Technologies Used

- Kotlin
- Java 25
- IntelliJ IDEA
- Gradle
- JUnit 5
- Jackson
- Dokka
- KDoc
- JaCoCo
- Ktlint
- Git and GitHub
- GitHub Actions

## Running the Application

Java 25 is required to run the application.

Clone the repository:

```bash
git clone https://github.com/BartlomiejGerc/luxury-car-rental.git
```

Navigate into the project:

```bash
cd luxury-car-rental
```

Build the application:

```bash
./gradlew build
```

Run the executable JAR:

```bash
java -jar build/libs/luxury-car-rental-2.0.jar
```

The application can also be run through Main.kt
in IntelliJ IDEA.

## Console Menu

| Option | Function |
|---|---|
| 1 | Add car |
| 2 | List all cars |
| 3 | Find car |
| 4 | Update car |
| 5 | Delete car |
| 6 | Add customer |
| 7 | List all customers |
| 8 | Find customer |
| 9 | Update customer |
| 10 | Delete customer |
| 11 | Create rental |
| 12 | List all rentals |
| 13 | Find rental |
| 14 | Update rental |
| 15 | Cancel rental |
| 16 | Search cars by brand |
| 17 | Filter cars by price |
| 18 | Customer rental history |
| 19 | Total rental revenue |
| 20 | Most popular car |
| 21 | Save all data |
| 22 | Load all data |
| 0 | Exit |

## Unit Testing

The application contains 55 JUnit tests covering
the main functionality of the system.

The tests cover:

- CRUD operations.
- Invalid car and customer IDs.
- Rental cost calculations.
- Many-to-many relationships.
- Searching and filtering.
- Rental reports.
- XML and JSON persistence.
- ID generation after loading data.
- Empty collections.

Run all tests:

```bash
./gradlew test
```

The generated test report can be found at:

`build/reports/tests/test/index.html`

## Code Coverage

JaCoCo is used to measure how much of the application
code is executed by the JUnit tests.

| Package | Instruction Coverage |
|---|---:|
| Services | 93% |
| Models | 100% |
| Persistence | 100% |
| Console interface | 0% |
| Overall coverage | 48% |

The overall coverage is lower because Main.kt handles
console input and output. The console functionality
is tested manually instead of through JUnit.

The coverage report can be found at:

`build/reports/jacoco/test/html/index.html`

## Gradle Tasks

| Command | Purpose |
|---|---|
| ./gradlew clean | Removes generated build files |
| ./gradlew build | Builds and verifies the application |
| ./gradlew test | Runs JUnit tests |
| ./gradlew dokkaGenerateHtml | Generates documentation |
| ./gradlew jacocoTestReport | Generates coverage reports |
| ./gradlew ktlintCheck | Checks Kotlin coding standards |
| ./gradlew ktlintFormat | Automatically formats code |
| ./gradlew jar | Generates the executable fat JAR |
| ./gradlew packageRelease | Generates a complete release package |

## Documentation

Dokka and KDoc are used to generate documentation
for the application's classes and functions.

The documentation explains the purpose of classes,
function parameters and return values.

The generated documentation website can be found at:

`build/dokka/html/index.html`

## GitHub Actions

GitHub Actions is used to automate the building,
testing, documentation and packaging of the application.

The workflow contains four jobs:

1. Build
2. Test
3. Documentation
4. Release

The workflow runs automatically when changes are
pushed to main or when a pull request is created
against main.

The following artifacts are generated:

- Jar with Dependencies
- Test report
- Code Coverage report
- KDoc Documentation Site
- Complete Release Package

These artifacts can be downloaded directly from
the GitHub Actions tab.

## Additional Gradle Functionality

An additional custom Gradle task called packageRelease
was implemented beyond the functionality covered
in the module labs.

This task combines the executable JAR, KDoc
documentation, JUnit test reports, JaCoCo coverage
reports and README into a single ZIP file.

The task can be executed using:

```bash
./gradlew packageRelease
```

The generated ZIP file is stored in:

`build/release/luxury-car-rental-2.0.zip`

This task is also integrated into GitHub Actions,
allowing release packages to be generated automatically.

## GitHub Development Workflow

GitHub was used throughout the development of the
application to manage changes and track progress.

The development workflow consisted of:

1. Creating an issue.
2. Creating a development branch.
3. Implementing and testing functionality.
4. Committing and pushing changes.
5. Creating a pull request.
6. Merging changes into main.
7. Closing issues and deleting completed branches.

This allowed the application to be developed
incrementally and made it easier to track changes
throughout the project.

## Version History

- V1.0 - Initial car and customer management functionality.
- V2.0 - Rental management, reporting, searching,
  filtering and data persistence.
- V3.0 - Final development tools, automated workflows,
  documentation and release packaging.

## Author

Bartlomiej Gerc

Creative Computing

South East Technological University

Software Development Tools - 2026