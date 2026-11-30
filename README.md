# Quick-Turn

Rolls saved hit and damage dice quickly.

## The Problem

When playing tabletop role-playing games, I noticed that it could 
take a long time for the game master to finish the turns of all of
the non-player characters in combat, which really slows down the
game. I plan on making a program that will speed up the turns for
the game master, so the players don't have to wait as long.

## How It Works

The java program can automatically roll all of the dice and make the
calculations for the game master during his turns in combat. All that
needs to be done is to tell the program who is moving and it will make
all the necessary rolls.

## Tech Stack

- **Language:** Java
- **Libraries:** java.util.ArrayList, java.io.ObjectOutputStream, java.io.FileOutputStream, java.io.IOException, java.io.ObjectInputStream, java.io.FileInputStream, and java.io.EOFException
- **External tools:** None

## Setup

Must have a recent version of java installed to run this program. both the QuickTurn.java and RollSet.java files are needed for the program. Run the QuickTurn.java file because it has the main method.

## Usage

After QuickTurn.java is set up and running, the program prompts the user and shows the commands they can use. The commands are case sensitive and the numbers next to them may be used instead when numbered. Sometimes there will be nothing that you are prompted for but it will be awaiting an input. In these cases what the user types will not be used so just press enter. These are there so that the user can read rolls or errors for as long as they want before moving on.
The CREATE command creates a template with a set of dice to roll. Then the user is prompted for a name (no repeats) and for the details of the dice in the template.
- The USE command will roll the dice of a template. The user is prompted for the name of the template and the dice of that template are rolled.
- The DELETE command will prompt the user for a template to be deleted.
- The SAVE command will prompt the user for a file to save the current templates in.
- The LOAD command will prompt the user for a file to load the current templates from.
- The EXIT command will leave the section you are in or the program.
- When available the LIST command will list all the current templates.
- When available the ALL command will roll the dice of all the templates one at a time.
- When available the DEFAULT command will use the default file (QuickTurnTemplates.txt).

## Roadmap

- [X] Templates can be created
- [X] Templates can be rolled
- [X] Templates can be deleted
- [X] The output is readable
- [X] The program can be exited
- [X] The program doesn't crash
- [X] Nonsensical rolls cannot be used
- [X] Everything loops until exited
- [X] Multiple templates can be created and used
- [X] Everything works correctly
- [X] The templates can be saved (schedule feature)
- [X] The templates can be loaded (schedule feature)
- [X] Different saves can be used (schedule feature)
- [X] All dice can be rolled at once to create an environment (schedule feature)
- [X] Confirmation for deletion, saving and loading

## Demo

[https://www.loom.com/Quick-Turn-Demo/](https://www.loom.com/share/9a74ab6acd9b40d5809aa23de762d174)

## Author

Elijah Eberly, [https://github.com/Elijah-Eberly/](https://github.com/Elijah-Eberly/)
