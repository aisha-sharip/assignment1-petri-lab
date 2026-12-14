# Assignment 1 — Petri Lab: Grow Your First Colony

**Student:** Aisha Sharip

## 1. Project Description

Petri Lab is a Java program that simulates a colony of microbes in a Petri dish. Each microbe has a name, species, energy, size, generation, and living status. During each tick, microbes consume energy, divide when they have enough energy, or die when their energy reaches zero. The program demonstrates object-oriented programming concepts such as encapsulation, abstraction, constructors, and object interaction. It also includes 30 tests covering normal, boundary, and invalid cases.

## 2. How to Compile and Run

### Requirements

- Java 17 or higher
- Terminal or IntelliJ IDEA

### Check the Java version

```bash
java -version
```

### Compile the project

```bash
javac -d out src/*.java
```

### Run the main simulation

```bash
java -cp out Main
```

### Run the tests

```bash
java -cp out PetriTests
```

### Expected Test Results

- Passed: 30
- Failed: 0

## 3. Screenshots and UML Class Diagram

### UML Class Diagram

![UML Class Diagram](docs/classes.png)

### Initial State and Invalid Input

![Initial State](docs/screenshots/main-start.png)

### Microbe Division

![Microbe Division](docs/screenshots/main-division.png)

### Microbe Death

![Microbe Death](docs/screenshots/main-death.png)

### Final Simulation Result

![Final Result](docs/screenshots/main-final.png)

### Normal Test Cases

![Normal Tests](docs/screenshots/tests-normal.png)

### Boundary Test Cases

![Boundary Tests](docs/screenshots/tests-boundary.png)

### Final Test Results

![Test Results](docs/screenshots/tests-results.png)

## 4. Design Decisions and Reflection

### Why are there no setters for species, energy, and generation?

There is no setter for species because the species of a microbe should not change after its creation. Therefore, it is declared as final. Energy should only change through methods such as eat(), live(), and divide(). A public setter could allow invalid energy values. Generation starts at 1 and increases when a new daughter microbe is created. It should not be changed directly from outside the class. This approach demonstrates encapsulation and protects the internal state of each object.

### Why does tick() save before, even though a daughter cannot divide in its first tick?

The tick() method saves the initial number of microbes in the variable before because new daughter microbes can be added during the division loop. Although a daughter microbe has a maximum energy of 50 and cannot divide immediately, it should only participate in the simulation starting from the next tick. Using before ensures that only microbes that existed at the beginning of the current tick are processed. This makes the simulation logic clear, correct, and consistent.

### One Bug and Its Solution

One bug identified during development was the generation number of daughter microbes. The constructor sets the generation to 1 by default. Without updating this value, a daughter microbe would have an incorrect generation number. The solution was to add the following line inside the divide() method:
```java
daughter.generation = generation + 1;
```
This ensures that every daughter microbe receives the correct generation number based on its parent.

## 5. AI Use

I used Gemini and other AI tools to better understand the main point of this assignment, create a short quiz for self-checking, and act as a tutor to help me think of answers and self-test questions so I could check my own work and make sure everything met the requirements.
