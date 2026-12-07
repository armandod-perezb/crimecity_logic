# Crime City

A text adventure game in Java, made for the POO & IHM 1 project.

## The story

It is midnight in Crime City. You are a police officer, and in this city some people have magic powers.

The phone rings in the middle of the night: your sister has been kidnapped by a trafficker who is also a sorcerer. He is keeping her at the top of a tower, behind an old warehouse. At sunrise he will leave the city with her.

You have until 6 a.m. to find her. Every action takes time, so choose your moves carefully.

## Installation

You need Git and a Java Development Kit (JDK), version 17 or later. To check your Java version:

javac -version

Download the project, extract it if necessary and go to the game folder:

cd projet-poo/crimecity

Compile and start the game:

javac -d bin -sourcepath src src/crimecity/Main.java
java -cp bin crimecity.Main

## Tests

## Tests

The tests are in crimecity/tests  and use JUnit 4. Download these two files into a crimecity/lib folder:

- [junit-4.13.2.jar](https://repo1.maven.org/maven2/junit/junit/4.13.2/junit-4.13.2.jar)
- [hamcrest-core-1.3.jar](https://repo1.maven.org/maven2/org/hamcrest/hamcrest-core/1.3/hamcrest-core-1.3.jar)

Then, from the crimecity folder (Linux, macOS or WSL):

javac -d bin/tests -cp "lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" $(find src tests -name "*.java")
java -cp "bin/tests:lib/junit-4.13.2.jar:lib/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore crimecity.CrimeCityTestSuite

On Windows (Git Bash), replace the : between the paths with ;.

`CrimeCityTestSuite` runs all the tests at once:

- Unit tests: characters, items, spells, exits and the command manager.
- Integration tests: the GO, TAKE, USE, DROP, ATTACK and CAST commands.
- Scenario tests (ScenarioTest): complete games, from typed commands to printed text.

## How to play

Type a command after the '>' sign and press Enter. Commands work in upper or lower case.

Each place shows its description, its items, its characters and its exits. Use the name of an exit to move, and the full name of an item or a character to interact with it:

> take detect scroll
You picked up detect scroll.
> use detect scroll
You learned a new spell!
> go street

Some tips:

- `USE` and `DROP` work on items in your backpack, so `TAKE` an item first. The backpack holds 5 items.
- Using a scroll teaches you its spell. Using a potion restores health or mana.
- You do not need to use a key: keep it in your backpack to open its door.
- While an enemy is alive, you cannot take items there, and you can only go back the way you came.
- `HELP` shows the commands, and `STATUS` shows how much time you have left.

## The places

- home: your apartment, where the game starts. There is a scroll that teaches the Detect spell.
- street: a dark street that leads to all the other places.
- police: your police station. Your colleague and the team are searching on their side.
- bar: your informant is waiting here. There is also an attack scroll and a mana potion.
- alley: a thug keeps the key of the warehouse.
- warehouse: locked with a key. A guard can stun you. There is a health potion, a healing scroll and a hidden note.
- tower: locked with a code. The sorcerer keeps your sister here.

## The characters

- Hero (magician): a police officer who can learn spells.
- Colleague: searches with the team and comes as backup at the end.
- Informant: a criminal who works with the police. He gives you the code of the tower.
- Thug: an enemy who keeps the warehouse key.
- Guard: an enemy who can stun you.
- Sorcerer (trafficker): the kidnapper. He uses dark magic to fight.
- Sister: the person you must rescue.

## How to win

Defeat the sorcerer at the top of the tower and stay with your sister. You call your colleagues, the police arrive and the sorcerer is arrested.

## How to lose

- You have no health left.
- The sun rises before you rescue your sister.

## Commands

The game starts with 360 minutes before sunrise. Each command takes some time. A command that fails takes no time.

- `GO <place>`: go to another place (for the tower: `GO tower <code>`). 20 min
- `ATTACK <enemy> [WITH <spell>]`: attack an enemy, with or without a spell. 10 min
- `CAST <spell>`: cast a spell you have learned. 10 min
- `TALK <character>`: talk to someone. 5 min
- `USE <item>`: use an item. 5 min
- `TAKE <item>`: put an item in your backpack. 2 min
- `DROP <item>`: leave an item here. 2 min
- `LOOK`: describe the place. 2 min
- `LOOK <name>`: examine an item or a character. 2 min
- `STATUS`: show your health, mana, remaining time and backpack. 0 min
- `HELP`: show the commands. 0 min
- `QUIT`: quit the game. 0 min