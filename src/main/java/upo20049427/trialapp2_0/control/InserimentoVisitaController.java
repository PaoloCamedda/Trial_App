package upo20049427.trialapp2_0.control;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import upo20049427.trialapp2_0.model.*;
import upo20049427.trialapp2_0.model.Record;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ResourceBundle;


import static java.lang.Integer.parseInt;
import static upo20049427.trialapp2_0.model.MioTrial.ricercaPaziente;
import static upo20049427.trialapp2_0.model.Parametro.*;
import static upo20049427.trialapp2_0.model.Parametro.CAPACITAPOLMONARE;
import static upo20049427.trialapp2_0.view.InserimentoVisitaApplication.Cancel;


public class InserimentoVisitaController implements Initializable {

    @FXML
    private Button buttonCancelVisita;

    @FXML
    private Button buttonIvioVisita;

    @FXML
    private Label labelCapacita;

    @FXML
    private Label labelNome;

    @FXML
    private Label labelPeso;

    @FXML
    private Label labelPressione;

    @FXML
    private Label labelTemp;

    @FXML
    private Label labelVisita;

    @FXML
    private Label myLabel;


    @FXML
    private TextField PazienteText;

    @FXML
    private Pane paneVisita;

    @FXML
    private TextField textDataVisita;

    @FXML
    private Slider temperaturaSlide;


    @FXML
    private TextField textPeso;



    @FXML
    private ChoiceBox<String> ChoisPolmone;

    @FXML
    private ChoiceBox<String> ChosiPressione;

    @FXML
    void ActionCancelVisita(ActionEvent event) throws IOException {
        Cancel(event);
    }

    @FXML
    void ActionInvioVisita(ActionEvent event) throws IOException {

        LocalDate data = null;
        Record.Visita v = null;
        Record control;
        control = ricercaPaziente(PazienteText.getText());
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        if (control != null) {
            try {
                v = new Record.Visita(LocalDate.parse(textDataVisita.getText(), formato));
            } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
                String exc = "Formato Data sbagliato";
                Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                alert.showAndWait();
            } catch (java.lang.RuntimeException a) {
                String exc = "Formato Data nullo";
                Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                alert.showAndWait();

            }

            try {
                v.aggiungiValues(Parametro.TMP, temperaturaSlide.getValue());
            } catch (java.lang.RuntimeException a) {
                v.aggiungiValues(Parametro.TMP, null);

            }
            try {
                v.aggiungiValues(PRESSIONE, ChosiPressione.getValue());
            } catch (java.lang.RuntimeException a) {
                v.aggiungiValues(PRESSIONE, null);
            }
            try {
                v.aggiungiValues(PESO, Double.parseDouble(textPeso.getText()));
            } catch (java.lang.RuntimeException a) {
                v.aggiungiValues(PESO, null);
            }
            try {
                v.aggiungiValues(CAPACITAPOLMONARE, ChoisPolmone.getValue());
            } catch (java.lang.RuntimeException a) {
                v.aggiungiValues(CAPACITAPOLMONARE, null);
            }

        control.addVisita(v);
        Cancel(event);

    }
        else
        {
            if((control==null)||(PazienteText.getText().isEmpty())||(textDataVisita.getText().isEmpty()))  {
                String exc = "Paziente inesistente o data errata";
                Alert alert = new Alert(Alert.AlertType.ERROR, exc);
                alert.showAndWait();
            }
        }



    }



        String [] SceltaBox = {"BASSA", "MEDIA", "ALTA"};


        double temperature;

        @Override
        public void initialize(URL url, ResourceBundle resourceBundle) {

            ChosiPressione.getItems().addAll(SceltaBox);
            //ChosiPressione.setOnAction(this::impostaBox);

            ChoisPolmone.getItems().addAll(SceltaBox);
           // ChoisPolmone.setOnAction(this::impostaBox);


            temperature =  temperaturaSlide.getValue();
            myLabel.setText(Double.toString(temperature) + "°");
            temperaturaSlide.valueProperty().addListener(new ChangeListener<Number>() {
                @Override
                public void changed(ObservableValue<? extends Number> observable, Number oldValue, Number newValue) {
                    double temperature = temperaturaSlide.getValue();
                    myLabel.setText(String.format("%.1f", temperature) + "°");
                }
            });
        }



}