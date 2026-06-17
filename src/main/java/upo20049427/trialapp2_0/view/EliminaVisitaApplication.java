package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;

public class EliminaVisitaApplication {
    static Stage popupStage = new Stage();
    public static void popUpRimuoviVisita () throws IOException {

        popupStage.setTitle("Elimina Visita");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("eliminaVisita-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 550);

        popupStage.setScene(scene);
        popupStage.show();
    }

    public static void CancelRimuoviVisita(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
