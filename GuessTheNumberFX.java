import java.util.Random;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class GuessTheNumberFX extends Application {

    Random random = new Random();
    int targetNumber = random.nextInt(100) + 1;
    int attempts = 0;
    boolean gameOver = false;
    int score = 0;

    @Override
    public void start(Stage stage) {

        Label title = new Label("Guess The Number");
        title.setFont(new Font(24));

        TextField guessInput = new TextField();
        guessInput.setPromptText("Enter your guess");

        Button guessButton = new Button("Check");
        Button newGameButton = new Button("New Game");

        Label message = new Label("Make a guess!");
        message.setFont(new Font(16));

        Label attemptsLabel = new Label("Attempts: 0");

        Label scoreLabel = new Label("Score: 0");
        scoreLabel.setFont(new Font(16));

        Label history = new Label();
        
        VBox layout = new VBox(15);
        layout.setStyle("-fx-alignment: center; -fx-padding: 20;");

       guessButton.setOnAction(e -> {

    if (gameOver) {
        return;
    }

    String input = guessInput.getText();

if (input.isEmpty()) {
    message.setText("Please enter a number.");
    return;
}

int guess;

try {
    guess = Integer.parseInt(input);
} catch (NumberFormatException ex) {
    message.setText("Please enter a valid number.");
    return;
}

if (guess < 1 || guess > 100) {
    message.setText("Enter a number between 1 and 100.");
    return;
}

    attempts++;
    attemptsLabel.setText("Attempts: " + attempts);

    if (guess > targetNumber) {
        message.setText("Too High!");
        history.setText(history.getText() + "\n" + guess + " → Too High!");

    } else if (guess < targetNumber) {
        message.setText("Too Low!");
        history.setText(history.getText() + "\n" + guess + " → Too Low!");

    } else {
    score = Math.max(10, 110 - (attempts * 10));

    message.setText("Correct! 🎉 Game Over!");
    history.setText(history.getText() + "\n" + guess + " → Correct! 🎉");

    scoreLabel.setText("Score: " + score);
    gameOver = true;
}
});

newGameButton.setOnAction(e -> {
    targetNumber = random.nextInt(100) + 1;
    attempts = 0;
    gameOver = false;
    score = 0;

    guessInput.clear();
    message.setText("Make a guess!");
    attemptsLabel.setText("Attempts: 0");
    scoreLabel.setText("Score: 0");
    history.setText("");
});

        layout.getChildren().addAll(
            title,
            guessInput,
            guessButton,
            newGameButton,
            message,
            attemptsLabel,
            scoreLabel,
            history
        );

        Scene scene = new Scene(layout, 500, 600);

        stage.setTitle("Guess The Number");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}