# Guess the Number Game 🎯

A simple desktop-based number guessing game built using Java and JavaFX. The player tries to guess a randomly generated number between 1 and 100.

## Features

- Generates a random number between 1 and 100
- Allows the player to enter guesses
- Provides "Too High" and "Too Low" feedback
- Tracks the number of attempts
- Handles invalid input
- Displays the game result when the correct number is guessed
- Includes a New Game button to start a new round
- JavaFX graphical user interface

## Technologies Used

- Java 21
- JavaFX
- Object-Oriented Programming (OOP)
- Event Handling
- Random Number Generation

## How the Game Works

1. The game generates a random number between 1 and 100.
2. The player enters a guess.
3. The player clicks the **Check** button.
4. The game compares the guess with the target number.
5. It displays whether the guess is too high or too low.
6. The number of attempts is updated.
7. When the correct number is guessed, the game displays the result.
8. The **New Game** button starts a new round with a new random number.

## How to Run

### Requirements

- JDK 21
- JavaFX SDK
- Visual Studio Code or another Java-compatible IDE

### Steps

1. Make sure JDK 21 and JavaFX are installed.
2. Open the project folder in your IDE.
3. Open `GuessTheNumberFX.java`.
4. Run the application.
5. The JavaFX game window will open.

## Project Structure

```text
GUESS-THE-NUMBER/
├── GuessTheNumberFX.java
├── JavaFXTest.java
└── README.md
```

## Learning Outcomes

- Build a JavaFX desktop application with interactive controls and visual feedback.
- Practice Java programming and event handling.
- Generate random values and compare user input with a target number.
- Implement attempt tracking, result messages, and input validation.
- Implement a New Game feature to restart the game.
- Run and debug a JavaFX application using JDK 21.