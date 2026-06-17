package upo20049427.trialapp2_0.control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

import static upo20049427.trialapp2_0.view.ConIDApplication.InserimentoPopUpConID;
import static upo20049427.trialapp2_0.view.InserimentoApplication.CancelInserimento;
import static upo20049427.trialapp2_0.view.InserimentoVisitaApplication.Cancel;
import static upo20049427.trialapp2_0.view.SenzaIDApplication.InserimentoPopUpSenzaID;

public class InserimentoController implements Initializable {

    @FXML
    private ChoiceBox<String> ChoiceBoxScelta;

    @FXML
    private Button buttonAnnulla;

    @FXML
    private Button buttonInvio;

    @FXML
    private Label labelScelta;

    @FXML
    void ActionAnnulla(ActionEvent event) throws IOException {
        CancelInserimento(event);
    }

    @FXML
    void ActionInvio(ActionEvent event) {

    }

    private String[] opzioni = {"senza ID", "con ID"};

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ChoiceBoxScelta.getItems().addAll(opzioni);
        ChoiceBoxScelta.setOnAction(this::impostaOpzione);
    }


    public void impostaOpzione(ActionEvent event) {
        String myOpzione = ChoiceBoxScelta.getValue();
        labelScelta.setText(myOpzione);
    }

    public void ActionInvioInserimanto(ActionEvent event) throws IOException {
        String selectedOption = labelScelta.getText();
        if (selectedOption.equals("senza ID")) {
            try {
                InserimentoPopUpSenzaID(); //apre la finsetra senzaID
            } catch (IOException e) {
                e.printStackTrace(); // Handle the exception appropriately
            }
        } else {
            if(selectedOption.equals("con ID")) {
                try {
                    InserimentoPopUpConID(); //apre la finestra conID
                } catch (IOException e) {
                    e.printStackTrace(); // Handle the exception appropriately
                }
            }
            else {
                String exc ="nessuna selezione riprova sceli nel box sopra";
                Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                alert.showAndWait();
            }
        }
    }

}
