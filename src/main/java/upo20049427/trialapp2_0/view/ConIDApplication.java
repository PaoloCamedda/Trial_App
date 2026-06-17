package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;
import upo20049427.trialapp2_0.model.MioTrial;
import upo20049427.trialapp2_0.model.Record;

import java.io.IOException;
import java.time.LocalDate;



import static upo20049427.trialapp2_0.model.MioTrial.pazienti;

public class ConIDApplication {

    static Stage popupStage = new Stage();
    public static void InserimentoPopUpConID () throws IOException {

        popupStage.setTitle("inserici Paziente con ID");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("inserimentoConID-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 550);

        popupStage.setScene(scene);
        popupStage.show();
    }



    public static void CancelConID(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
