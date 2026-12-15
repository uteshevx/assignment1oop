# Petri Lab

## What the program does

Microbes in a Petri dish are simulated by this program. Every microbe has a name, species, size, and energy. Microbes expend energy, divide, or die during each tick. After printing reports, the program displays the average energy and the strongest microbe.

## How to compile and run

Use Java 17 or later. Run the following from the project folder:

```text
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## Results (Screenshots)
## *Main*
![Main output](docs/screenshots/main1.png)

![Main output 2](docs/screenshots/main2.png)

![Main output 3](docs/screenshots/main3.png)

![Main output 4](docs/screenshots/main4.png)
## *Tests*
![All tests passing](docs/screenshots/tests.png)

## Class Diagram
![Class Diagram](docs/screenshots/classes.png)


## Design questions and bug

**Why are there no setters for species, energy, and generation?**

*The lifecycle of the microbe strictly regulates these fields. A daughter's generation is one higher than her parent's, a microbe's species never changes, and after construction its energy changes only through eating, living, or dividing. It would be possible for external code to violate these guidelines and produce invalid states if public setters were added.*

**Why does tick() save the count before processing the microbes?**

*When daughters are born, the total number of microbes varies, but the saved before value remains constant. As a result, only the microbes that were present in the dish at the beginning of the tick are processed by both loops. Even if the division rules later change, any newly created daughters are skipped and will only begin acting on the subsequent tick.*

**One bug I fixed**

Initially, I accidentally created `Microbe.js`. To make IntelliJ treat it as a Java file, I renamed it to `Microbe.java`.

Because IntelliJ IDEA did not have a Java module selected in the run configuration, I was unable to execute the program. I created a run configuration for Main after adjusting the project SDK and compiler output folder. The program then successfully launched.

## AI use

*I used ChatGPT and Gemini, two AI tools, for this project. ChatGPT was used to create the class diagram, review the README structure, and make sure everything was ready for submission, while Gemini served as an assistant, giving me instructions that I wrote down as code.*


