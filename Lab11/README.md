# Pupsik Army — Lab11

A small Swing CRUD application for managing an army of Pupsiks. Java 21 and Maven.

- View, add, edit and delete Pupsiks using the main window and modal dialogs.
- Sort the army by strength or health.
- Validate names, ranks, types and characteristics (0–100).
- Save the army to pupsiks.csv between runs.

## Structure

- model — abstract Pupsik, SoldierPupsik, MedicPupsik and Rank enum.
- repository — PupsikRepository interface and CSV implementation.
- service — PupsikService and two SortStrategy implementations.
- view — MainView and PupsikDialog.
- controller — connects GUI actions to the service.
- Main — application entry point.

The service uses polymorphism and the Strategy pattern. Changes are saved before replacing the in-memory army.

## Run

Open pom.xml as a Maven project in IntelliJ IDEA, select JDK 21 and run Main. The working directory must be Lab11. Run the Tests configuration or mvn test for the JUnit tests.

The CSV format is id;name;health;strength;rank;type. Names cannot contain semicolons or line breaks. Log4j2 writes to the console and logs/application.log. Mockito replaces the repository in business-logic tests.
