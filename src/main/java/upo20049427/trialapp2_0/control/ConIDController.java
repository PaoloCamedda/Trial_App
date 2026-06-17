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
import static upo20049427.trialapp2_0.model.Record.*;
import static upo20049427.trialapp2_0.view.ConIDApplication.CancelConID;

public class ConIDController {
    @FXML
    private TextField textNascita=new TextField();

    @FXML
    private TextField textNome=new TextField();
    @FXML
    private Button buttonCancelConID;

    @FXML
    private Button buttonInserimentoconID;



    @FXML
    void ActionCancelconID(ActionEvent event) throws IOException {
        CancelConID(event);
    }


    @FXML
    void ActionInvioConID(ActionEvent event) throws IOException {


        String id=textNome.getText();
        LocalDate registrazione= LocalDate.now();
        int i =0;
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        try
        {
            if(textNascita.getText().isEmpty()||textNome.getText().isEmpty()){
                String exc ="riempire i campi";
                Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                alert.showAndWait();}
            LocalDate annoNascita =LocalDate.parse(textNascita.getText(), formato);
            for(String s : getIds()){
                if (id.equals(s)){
                    String exc ="id gia presente ";
                    Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                    alert.showAndWait();

                }
            }
            pazienti.add( new Record(id,annoNascita,registrazione));

            i=1;
        }

        catch (ArrayIndexOutOfBoundsException |java.time.DateTimeException|NumberFormatException e)
        {

            String exc ="Formato data non valido. Assicurati di usare il formato AAAA-MM-GG. \n paziente non creato";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();
        }finally {
            if(i==1){ CancelConID(event);}
        }
    }
    }










