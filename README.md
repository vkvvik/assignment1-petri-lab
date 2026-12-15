# Petri Lab: Grow Your First Colony

## 1. What the program does
This is a simulation of microbes in a Petri dish.
Microbes eat food, lose energy every tick, split into two when they have 80+ energy, and die when energy is 0.
The dish keeps them in an array and runs the simulation tick by tick.
If you give bad values, the program fixes them or says no.


## 2. How to compile and run
```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots
![Main 1](docs/screenshots/main%20test1.png)
![Main 2](docs/screenshots/main%20test2.png)
![Main 3](docs/screenshots/main%20test3.png)
![Tests](docs/screenshots/PetriDish%20test.png)

## 4. Questions
**Why is there no setter for species, energy and generation?**
Species and generation are set at birth and never change. Energy should change only through eat(), live() and divide(), so the rules always work. For instance, setEnergy(0) wouldn't kill it.

**Why does tick() save `before`?**
add() makes count bigger during the loop.
With `before`, new daughters are skipped and start living only next tick.

**A bug I met and how I fixed it:**
In divide() I wrote `generation++` for the daughter's name.
It changed the parent's generation too, and the name was wrong.
I changed it like `generation + 1`, which does not change the parent.


## 5. AI use
I used Claude to understand Java topics, find bugs and make the class diagram.
