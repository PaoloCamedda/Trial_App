package upo20049427.trialapp2_0.control;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import upo20049427.trialapp2_0.model.Record;

import java.io.IOException;

import static upo20049427.trialapp2_0.model.MioTrial.pazienti;
import static upo20049427.trialapp2_0.view.CercaPazienteNomeApplication.CancelNome;


public class CercaPazienteNomeController {

    @FXML
    private Button INvioCerca;

    @FXML
    private Button cancelPazienteNome;

    @FXML
    private Label labelNome;

    @FXML
    private ListView<String> ListViewInserimento;


    @FXML
    private TextField textNome=new TextField();

    @FXML
    void ActionCancelNome(ActionEvent event) throws IOException {
        CancelNome(event);
    }

    @FXML
    void ActionInvioNomeCerca(ActionEvent event) throws IOException {

        String result =null;
        if(textNome.getText().isEmpty()){
            String exc ="riempire i campi";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();}
        else{
        for(Record p: pazienti)
        {
            if(textNome.getText().equals(p.getId()))  {

                result = "ID: " + p.getId() + "\n Data di Nascita: " + p.getNascita() + "\n Data di Inserimento: " + p.getRegistrazione()+"\n\n";


                ListViewInserimento.getItems().add(result);



            }}
        }




    }

}
