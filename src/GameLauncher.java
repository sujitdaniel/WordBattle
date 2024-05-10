import javafx.application.Application;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

// Enhanced version - May 9th development
// Added improved game mechanics and user experience
// Final optimization - May 10th - Bug fixes and performance improvements
public class GameLauncher extends Application {

    private HashMap<String, List<String>> wordsAndHints = new HashMap<>();
    private String currentWord;
    private List<String> currentHints;
    private int points = 100;
    private Label timeLabel = new Label("Time: 40");
    private TextField guessField = new TextField();
    private Button submitButton = new Button("Submit Guess");
    private VBox hintsBox = new VBox(5);
    private int timeLeft = 40;
    private int gameVersion = 3; // Version 3 - May 10th final optimization

    @Override
    public void start(Stage primaryStage) throws Exception {
        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);

        loadWordsAndHints("C:/Users/adani/Downloads/50_words_with_5_clues_5.txt");
        selectRandomWordAndHints();

        // Timer Task
        Task<Void> timerTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                for (; timeLeft > 0; timeLeft--) {
                    Platform.runLater(() -> timeLabel.setText("Time: " + timeLeft));
                    Thread.sleep(1000);
                }
                return null;
            }
        };

        submitButton.setOnAction(e -> checkGuess());

        root.getChildren().addAll(timeLabel, guessField, submitButton, hintsBox);
        Scene scene = new Scene(root, 400, 300);

        primaryStage.setTitle("Guessing Game - Final Version");
        primaryStage.setScene(scene);
        primaryStage.show();

        // Start timer
        Thread timerThread = new Thread(timerTask);
        timerThread.start();
    }

    private void loadWordsAndHints(String filePath) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            String currentWord = "";
            while ((line = reader.readLine()) != null) {
                if (!line.startsWith("-")) { // Word line
                    currentWord = line.trim();
                    wordsAndHints.put(currentWord, new ArrayList<>());
                } else { // Hint line
                    wordsAndHints.get(currentWord).add(line.substring(2).trim()); // Remove "- " from hint
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void selectRandomWordAndHints() {
        Random rand = new Random();
        List<String> keysAsArray = new ArrayList<>(wordsAndHints.keySet());
        currentWord = keysAsArray.get(rand.nextInt(keysAsArray.size()));
        currentHints = wordsAndHints.get(currentWord);

        for (int i = 0; i < currentHints.size(); i++) {
            Label hintLabel = new Label("Hint " + (i + 1));
            int finalI = i;
            hintLabel.setOnMouseEntered(e -> {
                points -= 20;
                hintLabel.setText(currentHints.get(finalI));
            });
            hintsBox.getChildren().add(hintLabel);
        }
    }

    private void checkGuess() {
        if (guessField.getText().equalsIgnoreCase(currentWord.substring(0, currentWord.length() - 1))) {
            System.out.println("Correct! Your points: " + points);
            Platform.exit();
        } else {
        	System.out.println(currentWord);
            System.out.println("Try again!");
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
