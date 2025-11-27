
package segundoparcial_ezequiel_alanis;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class SegundoParcial_Ezequiel_Alanis extends Application {

    
    public static void main(String[] args) {

        Application.launch();
    }

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/vista/formPrincipal.fxml"));

        Scene scene = new Scene(loader.load());

        stage.setScene(scene);
        stage.setTitle("Segundo Parcial - Ezequiel Alanis");
        stage.show();
    }

}
