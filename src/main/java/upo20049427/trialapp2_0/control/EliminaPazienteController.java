package upo20049427.trialapp2_0.control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import upo20049427.trialapp2_0.model.Record;

import java.io.IOException;

import static upo20049427.trialapp2_0.model.MioTrial.pazienti;
import static upo20049427.trialapp2_0.model.MioTrial.ricercaPaziente;
import static upo20049427.trialapp2_0.model.Record.removeSetId;
import static upo20049427.trialapp2_0.view.EliminaPazienteApplication.CancelEliminaPaziente;

public class EliminaPazienteController {

    @FXML
    private Button buttonCancelEliminaPaziente;

    @FXML
    private Button invioEliminaPaziente;

    @FXML
    private Label labelNomeRimuovi;

    @FXML
    private TextField textNomeRimuovi;

    @FXML
    void ActionCancelEliminaPaziente(ActionEvent event) throws IOException {
        CancelEliminaPaziente(event);
    }

    @FXML
    void ActionInvioElminapaz(ActionEvent event) throws IOException{
        if (textNomeRimuovi.getText().isEmpty()){
            String exc ="Riempire il campo";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();

        }
        Record control= ricercaPaziente(textNomeRimuovi.getText());


        if((control==null)&&( (!textNomeRimuovi.getText().isEmpty()))){String exc ="Pazziente non trovato";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait(); }


        removeSetId(control);
        pazienti.remove(control);
        CancelEliminaPaziente(event);
    }

}
