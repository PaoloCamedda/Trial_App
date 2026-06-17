package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;

public class CercaPazienteRangeApplication {

    static Stage popupStage = new Stage();
    public static void InserimentoPopUPRange () throws IOException {

        popupStage.setTitle("Inserimento Visita");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("cercaPazienteRange-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 700);

        popupStage.setScene(scene);
        popupStage.show();
    }





    public static void CancelRange(ActionEvent event) throws IOException {

        popupStage.close();
    }


}
