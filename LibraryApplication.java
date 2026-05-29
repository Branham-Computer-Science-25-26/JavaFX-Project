import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;


// Main class that launches the JavaFX program
public class LibraryApplication extends Application {

    // This method runs automatically when the app starts
    @Override
    public void start(Stage stage) throws IOException {

        // Loads the FXML file that contains the UI layout
        FXMLLoader fxmlLoader =
                new FXMLLoader(LibraryApplication.class.getResource("button.fxml"));

        // Creates the window scene with width 400 and height 500
        Scene scene = new Scene(fxmlLoader.load(), 400, 500);

        // Sets the title shown at the top of the window
        stage.setTitle("Library System");

        // Adds the scene to the stage (window)
        stage.setScene(scene);

        // Displays the window on the screen
        stage.show();
    }
}