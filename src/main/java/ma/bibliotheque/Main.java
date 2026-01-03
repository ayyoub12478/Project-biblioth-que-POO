package ma.bibliotheque;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;

/**
 * Point d'entrée principal de l'application JavaFX
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Chargement de la vue principale (FXML)
        Parent root = FXMLLoader.load(
                getClass().getResource("/fxml/MainView.fxml")
        );

        Scene scene = new Scene(root, 800, 600);

        stage.setTitle("Gestion de Bibliothèque");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
