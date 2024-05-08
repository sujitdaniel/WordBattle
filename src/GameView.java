import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GameView extends Application {

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();

        // Create a VBox for center alignment
        VBox centerBox = new VBox(20);
        centerBox.setAlignment(Pos.CENTER);

        // Create Start button
        Button startButton = new Button("Start");
        startButton.setOnAction(event -> {
            // Add your logic for starting the game here
            System.out.println("Game started!");
        });

        // Create Quit button
        Button quitButton = new Button("Quit");
        quitButton.setOnAction(event -> {
            // Add your logic for quitting the game here
            System.out.println("Game quit!");
            primaryStage.close();
        });

        // Add buttons to the center VBox
        centerBox.getChildren().addAll(startButton, quitButton);

        // Set center VBox in the BorderPane
        root.setCenter(centerBox);

        Scene scene = new Scene(root, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Start Page");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
