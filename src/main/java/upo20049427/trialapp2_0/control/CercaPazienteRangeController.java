package upo20049427.trialapp2_0.control;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import upo20049427.trialapp2_0.model.Record;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;

import static upo20049427.trialapp2_0.model.MioTrial.pazienti;
import static upo20049427.trialapp2_0.view.CercaPazienteRangeApplication.CancelRange;

public class CercaPazienteRangeController implements Initializable {

    @FXML
    private Button buttonCancelRange;

    @FXML
    private Button invioRange;

    @FXML
    private Label labelMassima;

    @FXML
    private ListView<String> listViewEtà;

    @FXML
    private Label labelMax;

    @FXML
    private Label labelMin;

    @FXML
    private Label labelMinima;

    @FXML
    private Label labelRange;

    @FXML
    private Spinner<Integer> spinnerMax;

    @FXML
    private Spinner<Integer> spinnerMin;

    @FXML
    void ActionCancelRange(ActionEvent event) throws IOException {

        CancelRange(event);
    }


    int currentValueMin, currentValueMax;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        SpinnerValueFactory<Integer> valueFactoryMin = new SpinnerValueFactory.IntegerSpinnerValueFactory(1 , 200);
        valueFactoryMin.setValue(1);
        spinnerMin.setValueFactory(valueFactoryMin);
        currentValueMin = spinnerMin.getValue();

        spinnerMin.valueProperty().addListener(new ChangeListener<Integer>() {
            @Override
            public void changed(ObservableValue<? extends Integer> observableValue, Integer integer, Integer t1) {
                currentValueMin = spinnerMin.getValue();

            }
        });



        SpinnerValueFactory<Integer> valueFactoryMax = new SpinnerValueFactory.IntegerSpinnerValueFactory(1 , 200);
        valueFactoryMin.setValue(1);
        spinnerMax.setValueFactory(valueFactoryMax);
        currentValueMax = spinnerMax.getValue();

        spinnerMax.valueProperty().addListener(new ChangeListener<Integer>() {
            @Override
            public void changed(ObservableValue<? extends Integer> observableValue, Integer integer, Integer t1) {
                currentValueMax = spinnerMax.getValue();

            }
        });

    }

    @FXML
    void ActionInvioRange(ActionEvent event) {
        Integer max= spinnerMax.getValue();
        Integer min= spinnerMin.getValue();
        if(min>max){
            String exc ="Range sbagliato";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();}
        Integer eta;
        String result;
        for(Record p:pazienti) {

            eta = LocalDate.now().getYear() - p.getNascita().getYear();
            if ((eta>=min) && (eta <= max)) {


                result = "ID: " + p.getId() + "\nData di Nascita: " + p.getNascita() + "\n Data di Inserimento: " + p.getRegistrazione()+"\n\n";


                listViewEtà.getItems().add(result);

            }
        }



    }

}
