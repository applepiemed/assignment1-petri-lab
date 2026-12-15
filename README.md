# Petri Lab: Grow Your First Colony

## 1. What the program does
The program simulates a colony of microbes in a Petri dish. Each microbe has
energy and size: it eats, burns energy every tick, divides when it has enough
energy and dies when energy reaches 0. The dish stores microbes in a fixed-size
array and moves time forward one tick at a time. Both classes protect their data:
invalid values are replaced with defaults or rejected, so the program never crashes.

## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```
Requires Java 17 or newer.

## 3. Screenshots
Main output:

![Main output](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 4. Questions
**Why is there no setter for species, energy and generation?**

species is final because a microbe's species does not change, while generation is fixed at birth: divide() sets the daughter's generation inside the class. energy changes only through the rules in eat() and live(), so a setter would let callers assign arbitrary values and bypass that logic. Overall, this follows encapsulation so the class protects its own state.

**Why does tick() save `before`?**

Adding new microbes in the second loop increases count, so iterating up to count without before would reach daughters born during the same tick. Saving before ensures only microbes present at the start of the tick participate. It also keeps the rule independent of whether a newborn daughter would lack energy (50 or less) to divide anyway.

**A bug I met and how I fixed it**

setSize checked <= 0.5 || >= 10.0, which rejected valid boundary values and still passed NaN because comparisons with NaN evaluate to false. I fixed it by checking the valid range directly: size >= 0.5 && size <= 10.0. Boundary values are now accepted, and NaN fails this check because every comparison with NaN is false.

## 5. AI use

Tool: Claude (claude.ai). Used for: explaining Java from zero (classes, constructors, arrays, loops), reviewing my code and finding bugs. Claude gave me step-by-step skeletons and example code for parts of PetriDish (tick, removeDead, strongest, averageEnergy, printReport), most of PetriTests checks and the PlantUML text for the diagram. I typed, ran and fixed the code myself and can explain every part. Prompts are saved.