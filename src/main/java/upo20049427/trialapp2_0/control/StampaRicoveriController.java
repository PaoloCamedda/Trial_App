package upo20049427.trialapp2_0.control;



import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import upo20049427.trialapp2_0.model.Parametro;
import upo20049427.trialapp2_0.model.Record;
import upo20049427.trialapp2_0.model.Visita2;

import java.io.IOException;

import static upo20049427.trialapp2_0.model.MioTrial.pazienti;
import static upo20049427.trialapp2_0.view.StampaRicoveriApplication.CancelStampa;
public class StampaRicoveriController {



        @FXML
        private Button CanceStampa;

        @FXML
        private Button BottonAvvia;

        @FXML
        private ListView<String> ListViewStampa;



        @FXML
        void ActionCancelStampa(ActionEvent event) throws IOException {
                CancelStampa(event);
        }

    @FXML
    void BottonAvviaEvent(ActionEvent event) {
        String result =null;
        String visit = null;
        for(Record p: pazienti)
        {
            result = "ID: " + p.getId() + "\n Data di Nascita: " + p.getNascita() + "\n Data di Inserimento: " + p.getRegistrazione()+"\n\n";
            ListViewStampa.getItems().add(result);

            for (Record.Visita visita : p.getVisite()) {
                visit = ("\tData: " + visita.getData() + "\n" +"\tTemperatura: " + visita.getValues().get(Parametro.TMP) + "\n" +"\tPressione: " + visita.getValues().get(Parametro.PRESSIONE) + "\n" +
                "\tPeso: " + visita.getValues().get(Parametro.PESO) + "\n"+"\tCapacita_polmonare: " + visita.getValues().get(Parametro.CAPACITAPOLMONARE) + "\n"+
                "\n");

                ListViewStampa.getItems().add(visit);
            }



            }
        }




    }









