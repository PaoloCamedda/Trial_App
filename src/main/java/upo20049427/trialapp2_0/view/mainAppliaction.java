package upo20049427.trialapp2_0.view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import upo20049427.trialapp2_0.mainApp;

import java.io.IOException;

import static upo20049427.trialapp2_0.model.MioTrial.*;
import static upo20049427.trialapp2_0.model.MioTrial.filePathData;


/**
 * classe main per l applicazione
 */
public class mainAppliaction extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(mainApp.class.getResource("main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 550);
        stage.setTitle("Trial App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        pazienti = caricaDaFile(filePathData);

        launch();
    }
}