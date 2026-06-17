package upo20049427.trialapp2_0.control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import upo20049427.trialapp2_0.model.Record;
import upo20049427.trialapp2_0.model.Visita2;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.InputMismatchException;

import static upo20049427.trialapp2_0.model.MioTrial.ricercaPaziente;
import static upo20049427.trialapp2_0.view.EliminaVisitaApplication.CancelRimuoviVisita;

public class EliminaVisitaController {

    @FXML
    private Button buttonCancelVisita;

    @FXML
    private Button buttonInvioCancellazioneVisita;

    @FXML
    private Label labelDataVisita;

    @FXML
    private Label labelNomeRimuovi;

    @FXML
    private TextField textDataVisita;

    @FXML
    private TextField textNomeRimuovi;

    @FXML
    void ActionCancelVisitaInserimento(ActionEvent event) throws IOException {
        CancelRimuoviVisita(event);
    }

    @FXML
    void ActionInvioElimina(ActionEvent event) throws IOException{

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        Record control= ricercaPaziente(textNomeRimuovi.getText());
        if((control==null)||( (!textNomeRimuovi.getText().isEmpty()))){String exc ="Pazziente non trovato o vuoto";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait(); }
        try
        {


           LocalDate data= LocalDate.parse(textDataVisita.getText(), formato);




            for(Record.Visita v : control.getVisite())
            {
                if(v.getData().equals(data)) {control.deleteVisita(v); CancelRimuoviVisita(event);}
            }

        }

        catch (InputMismatchException e)
        {
            if(textDataVisita.getText().isEmpty()){
                String exc ="Inserire Data";
                Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                alert.showAndWait(); }
            String exc ="Formato Data sbagliato";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();

        }


    }

}
