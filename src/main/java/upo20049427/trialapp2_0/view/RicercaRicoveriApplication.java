package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;

public class RicercaRicoveriApplication {

    static Stage popupStage = new Stage();

    public static void CercaPopUPRicoveri() throws IOException {

        popupStage.setTitle("Ricerca Ricoveri");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("RicercaDataRicoveri-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 800);

        popupStage.setScene(scene);
        popupStage.show();
    }

    public static void CancelRicoveri(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
