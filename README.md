# OOP Assignment 1 — FootballPlayer & Team

**Course:** CS 2155 Object-Oriented Programming (Java)  
**Institution:** Astana IT University  
**Variant:** 8 (`FootballPlayer` / `Team`)

## Overview
This project models a football player management system using two core classes:
- **`FootballPlayer`**: Represents an individual player with a unique auto-generated ID (`nextId`), name, position, jersey number, market value, availability status, goals, and assists. Includes input validation (`IllegalArgumentException`), multiple constructors (`this(...)`), overridden `toString()`, and behavior methods (`recordMatchStats`, `train`, `toggleAvailability`).
- **`Team`**: Container class managing an array/collection of `FootballPlayer` objects. Supports adding, removing by ID, searching by ID/name, handling full/empty states, and computing statistics (player count, available players, average market value, top scorer).
- **`Main`**: Demonstrates all features of both classes without user input, including `try/catch` handling for invalid inputs.
- **`FootballPlayerTest`**: Contains automated checks covering normal flow, boundary values, and invalid inputs, printing `PASS`/`FAIL` and final verification status.

## How to Run
1. Open the project in IntelliJ IDEA (or compile via terminal inside `src/`):
   ```bash
   javac src/*.java
    ```bash
   javac src/*.java
   ```
2. Run the main demo:
   ```bash
   java -cp src Main
   ```
3. Run the test suite:
   ```bash
   java -cp src FootballPlayerTest
   ```
