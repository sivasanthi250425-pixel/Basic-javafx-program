
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // Create a Label
        Label label = new Label("Welcome to JavaFX");

        // Create a Button
        Button button = new Button("Click Me");

        // Handle button click event
        button.setOnAction(e -> {
            label.setText("Button Clicked Successfully!");
        });

        // Create a layout
        VBox root = new VBox(20);
        root.getChildren().addAll(label, button);

        // Create a Scene
        Scene scene = new Scene(root, 400, 200);

        // Set Stage properties
        stage.setTitle("JavaFX Event Handling");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
