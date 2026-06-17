package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;


public class CercaPazienteNomeApplication {

    static Stage popupStage = new Stage();

    public static void CercaPopUPNome() throws IOException {

        popupStage.setTitle("Cerca Paziente");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("CercaPazienteNome-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 800);

        popupStage.setScene(scene);
        popupStage.show();
    }

    public static void CancelNome(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
