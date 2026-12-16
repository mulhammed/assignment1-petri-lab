# Petri Lab

## About the project

This program simulates microbes in a Petri dish. Microbes can eat, lose energy, divide and die. The program runs for eight ticks and displays the state of the dish after each tick.

## How to compile and run

Compile:

```bash
javac -d out src/*.java
```

Run the simulation:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```

## Screenshots

### Simulation

![Simulation](docs/screenshots/main.png)

### Tests

![Tests](docs/screenshots/tests.png)

## Class diagram

![Class diagram](docs/classes.png)

## Questions

**1. Why are there no setters for species, energy and generation?**

Species should not change after creation. Energy changes through eating, living and division. Generation changes when a new microbe is created.

**2. Why do we save count in before during tick()?**

The number of microbes can increase during division. Saving count prevents newborn microbes from being processed in the same tick, even if they cannot divide because their energy is too low.

**3. What bug did I face and how did I fix it?**

I placed the PetriTests code in the wrong Java file. I fixed it by moving the code to PetriTests.java and restoring PetriDish.java.

## AI usage

I used ChatGPT to understand Java methods, review code, find errors and get implementation examples. It also helped with the class diagram and README.
