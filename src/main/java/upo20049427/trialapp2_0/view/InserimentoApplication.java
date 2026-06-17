package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;
import upo20049427.trialapp2_0.model.MioTrial;
import upo20049427.trialapp2_0.model.Record;

import java.io.IOException;
import java.time.LocalDate;



public class InserimentoApplication {
    static Stage popupStage = new Stage();
    public static void InserimentoPopUP () throws IOException {

        popupStage.setTitle("Scelta paziente");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("Inserimento-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 550);

        popupStage.setScene(scene);
        popupStage.show();

    }


    public static void CancelInserimento(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
