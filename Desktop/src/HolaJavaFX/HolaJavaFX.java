package HolaJavaFX;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class HolaJavaFX extends Application {
	
    @Override
    public void start(Stage stage) {
        stage.setScene(new Scene(new StackPane(new Label("Hola JavaFX")), 400, 200));
        stage.setTitle("Hola JavaFX");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
    
