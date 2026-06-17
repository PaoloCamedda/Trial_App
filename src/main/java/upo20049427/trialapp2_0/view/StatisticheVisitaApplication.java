package upo20049427.trialapp2_0.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;

/**
 * classe che si occupa della statistica visita
 */

public class StatisticheVisitaApplication {

    static Stage popupStage = new Stage();

    /**
     * lancia la sciena della statistica visita
     * @throws IOException
     */
    public static void StatisticaPopUPVisita () throws IOException {

        popupStage.setTitle("Statistiche Visita");


        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("StatisticheVisitia-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 800);

        popupStage.setScene(scene);
        popupStage.show();
    }

    public static void CancelStatistiche(ActionEvent event) throws IOException {

        popupStage.close();
    }
}
