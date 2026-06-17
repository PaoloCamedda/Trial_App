package upo20049427.trialapp2_0.control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import upo20049427.trialapp2_0.model.Record;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static upo20049427.trialapp2_0.model.MioTrial.pazienti;
import static upo20049427.trialapp2_0.view.RicercaRicoveriApplication.CancelRicoveri;


public class RicercaRicoveriController {



    @FXML
    private Button BottonAvvia;

    @FXML
    private Button CanceRicerca;

    @FXML
    private ListView<String> ListViewRicerca;

    @FXML
    private Pane planeRicerca;

    @FXML
    private TextField dataText;

    @FXML
    private TextField dataTextA;

    @FXML
    void ActionCancelRicerca(ActionEvent event) throws IOException {
        CancelRicoveri(event);
    }

    @FXML
    void BottonAvviaEvent(ActionEvent event)  throws IOException {
        String result=null;


        try{

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate A =LocalDate.parse(dataTextA.getText(), formato);
            LocalDate DA =LocalDate.parse(dataText.getText(), formato);

            for (Record p : pazienti){


                if ((p.getRegistrazione().compareTo(A) <= 0)&&(p.getRegistrazione().compareTo(DA)>=0)) {

                    result = "ID: " + p.getId() + "\n Data di Nascita: " + p.getNascita() + "\n Data di Inserimento: " + p.getRegistrazione()+"\n\n";
                    ListViewRicerca.getItems().add(result);

                }

            }





        }

        catch (ArrayIndexOutOfBoundsException |java.time.DateTimeException|NumberFormatException e)
        {

            String exc ="Formato data non valido. Assicurati di usare il formato AAAA-MM-GG. \n ";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();
        }
        catch (java.lang.RuntimeException e){
            String exca ="Formato data non valido. Assicurati di usare il formato AAAA-MM-GG. \n";
            Alert alert = new Alert(Alert.AlertType.ERROR, exca);
            alert.showAndWait();

        }




    }


}
