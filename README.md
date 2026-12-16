# Petri Lab: Grow Your First Colony

## 1. Overview
This Java program simulates the life cycle of a microbe colony inside a Petri dish over discrete time steps (ticks). Each `Microbe` can consume food, burn energy based on its size, divide into a daughter cell when its energy reaches 80 or higher, and die if its energy drops to zero. The `PetriDish` class stores microbes in a fixed-size array, advances time tick by tick, compacts the array by removing dead cells, and computes colony statistics such as the strongest microbe and average energy. All constructors and setters validate input parameters so invalid data never corrupts an object's state.

## 2. How to Compile and Run
Open a terminal in the root directory of the repository (`assignment1-petri-lab`) and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
Main Simulation Output
Unit Tests Output (PetriTests)

## 4. Reflection & Design Questions
Why are there no setters for species, energy, and generation?

A microbe is species is a permanent biological characteristic (final), so it should never change after creation. Meanwhile, energy and generation represent controlled internal states that must only change through certain actions like eat(), live(), and divide(), preventing external code from arbitrarily altering energy or falsifying a microbe's lineage.

Why does tick() save before = count, even though a daughter (energy <= 50) could not divide in its first tick anyway?

During step 3 of tick(), adding daughter cells via add(daughter) increments count. Saving before = count before the loops ensures that the loop boundaries remain fixed to the microbes that existed at the start of the tick, preventing newly created daughter cells from being processed in the same tick in which they were born.

One bug I encountered and how I fixed it:

At first, I tried running PetriTests.java directly in the terminal before compiling it, which caused a command recognition error. I fixed this by compiling all source files into the out/ directory using javac -d out src/*.java and running the compiled classes with java -cp out PetriTests (as well as running directly via IntelliJ IDEA).

## 5. AI Use & Acknowledgment
I acknowledge the use of Gemini, Claude as a learning and documentation assistant during this assignment. Specifically, Gemini was used to:

Clarify the assignment specification, edge cases (such as preventing integer overflow in eat(int food)), and UML class diagram conventions.

Assist in structuring and drafting the text for this README.md file.

Java codes (Microbe.java, PetriDish.java, Main.java, and PetriTests.java) were checked, and verified by AI tools for errors. Most of the codes were manually with IDE AI code completion turned off.
