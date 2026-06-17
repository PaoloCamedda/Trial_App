package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;

public class EliminaPazienteApplication {

    static Stage popupStage = new Stage();
    public static void popUpEliminaPaziente() throws IOException {

        popupStage.setTitle("Elimina Paziente");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("EliminaPaziente-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 550);

        popupStage.setScene(scene);
        popupStage.show();
    }

    public static void CancelEliminaPaziente(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
