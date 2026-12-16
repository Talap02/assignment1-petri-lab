# Petri Lab: Grow Your First Colony

## 1. Overview
This Java program simulates the life cycle of a microbe colony inside a Petri dish over discrete time steps (ticks)[cite: 5, 14]. Each `Microbe` can consume food, burn energy based on its size, divide into a daughter cell when its energy reaches 80 or higher, and die if its energy drops to zero. The `PetriDish` class stores microbes in a fixed-size array, advances time tick by tick, compacts the array by removing dead cells, and computes colony statistics such as the strongest microbe and average energy. All constructors and setters validate input parameters so invalid data never corrupts an object's state.

## 2. How to Compile and Run
Open a terminal in the root directory of the repository (`assignment1-petri-lab`) and run:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
