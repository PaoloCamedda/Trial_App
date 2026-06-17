package upo20049427.trialapp2_0.control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import upo20049427.trialapp2_0.model.Record;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static upo20049427.trialapp2_0.model.MioTrial.pazienti;
import static upo20049427.trialapp2_0.view.ConIDApplication.CancelConID;
import static upo20049427.trialapp2_0.view.SenzaIDApplication.CancelSenzaID;

/**
 * classe che si occupa del inserimento senza id
 */

public class SenzaIDController {

    @FXML
    private Button buttonCancelVisita;

    @FXML
    private Button buttonInserimentoSenzaID;

    @FXML
    private TextField textNascitaSenzaID;

    @FXML
    void ActionCancelSenzaID(ActionEvent event) throws IOException {
        CancelSenzaID(event);
    }
    @FXML
    void ActionInvioSenzaID(ActionEvent event) throws  IOException{




        int i =0;
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        try
        {
            if(textNascitaSenzaID.getText().isEmpty()){
                String exc ="riempire i campi";
                Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                alert.showAndWait();}
            LocalDate annoNascita =LocalDate.parse(textNascitaSenzaID.getText(), formato);
            pazienti.add( new Record(annoNascita,LocalDate.now()));

            i=1;
        }

        catch (ArrayIndexOutOfBoundsException |java.time.DateTimeException|NumberFormatException e)
        {
            String exc ="Formato data non valido. Assicurati di usare il formato AAAA-MM-GG. \n paziente non creato";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();

        }finally {
            if(i==1){ CancelSenzaID(event);}
        }

        }

    }

