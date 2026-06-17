package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;

/**
 * classe che gestisce l'application dell'inserimento senza id
 */

public class SenzaIDApplication {
    static Stage popupStage = new Stage();

    /**
     * lancia la scena di inserimento no id
     * @throws IOException
     */
    public static void InserimentoPopUpSenzaID() throws IOException {

        popupStage.setTitle("Inserimento paziente senza ID");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("inserimentoSenzaID-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 550);

        popupStage.setScene(scene);
        popupStage.show();
    }


    /**
     * chiude la scena
     * @param event clic mouse
     * @throws IOException
     */

    public static void CancelSenzaID(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
