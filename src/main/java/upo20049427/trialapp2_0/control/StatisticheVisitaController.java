package upo20049427.trialapp2_0.control;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import upo20049427.trialapp2_0.model.Parametro;
import upo20049427.trialapp2_0.model.Record;
import upo20049427.trialapp2_0.model.Visita2;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import static java.lang.Double.MAX_VALUE;
import static java.lang.Double.MIN_VALUE;
import static upo20049427.trialapp2_0.model.MioTrial.ricercaPaziente;
import static upo20049427.trialapp2_0.model.Parametro.*;
import static upo20049427.trialapp2_0.model.Parametro.CAPACITAPOLMONARE;
import static upo20049427.trialapp2_0.view.StatisticheVisitaApplication.CancelStatistiche;

/**
 * classe controller per la statisctica visita
 */

public class StatisticheVisitaController implements Initializable {

    @FXML
    private Button CanceStatistica;

    @FXML
    private ListView<String> ListViewStatistica;

    @FXML
    private Button InvioStatistiche;


    @FXML
    private TextField textStatstiche;

    @FXML
    private ChoiceBox<String> choiceStaticstiche;

    @FXML
    void ActionCancelStatistiche(ActionEvent event) throws IOException {
        CancelStatistiche(event);
    }

    private String[] opzioni = {"Temperatura", "Pressione", "Capacità polmonare", "Peso"};

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        choiceStaticstiche.getItems().addAll(opzioni);
        choiceStaticstiche.setOnAction(this::impostaOpzione);
    }

    /**
     * imposta l opzione per il tipo di parametro sulla quale eseguire la statistica
     * @param event
     */
    public void impostaOpzione(ActionEvent event) {
        String scelta = choiceStaticstiche.getValue();

    }



    @FXML
    void ActionInvioStatVisita(ActionEvent event) {

        Record control;
        control=ricercaPaziente(textStatstiche.getText());
        int x=0;
        List<Record.Visita> lista = control.getVisite();


        if(control==null){

            String exc ="Paziente non trovato";
            Alert alert = new Alert(Alert.AlertType.ERROR, exc);
            alert.showAndWait();
        }


            if (choiceStaticstiche.getValue().equals("Temperatura")) {
                Double result = 0.00;
                double max = MIN_VALUE;
                double min = MAX_VALUE;
                int i = 0;

                for (Record.Visita v : lista) {
                    if (v.getValues().containsKey(Parametro.TMP)) {
                        i++;
                        Double temperatura = (Double) v.getValue(Parametro.TMP);
                        result += temperatura;
                        max = Math.max(max, temperatura);
                        min = Math.min(min, temperatura);
                    }
                }
                result = result / i;
                String str = "il paziente " + control.getId() + " ha le seguenti temperature \n" + "minima :" + min + "\nmassima :" + max + "\nper una media di :" + result;
                ListViewStatistica.getItems().add(str);
            }

        if(choiceStaticstiche.getValue().equals("Pressione")) {

            int b = 0;
            int n = 0;
            int a = 0;

            for (Record.Visita v : lista) {
                if (v.getValues().containsKey(PRESSIONE)) {
                    if (v.getValue(PRESSIONE).equals("BASSA")) b++;

                    else if (v.getValue(PRESSIONE).equals("MEDIA")) {
                        n++;

                    } else if (v.getValue(PRESSIONE).equals("ALTA")) a++;
                }
            }

            ListViewStatistica.getItems().add(control.getId() + " ha avuto le seguenti pressioni ");
            ListViewStatistica.getItems().add("Bassa :");

            while (b > 0) {


                ListViewStatistica.getItems().add("+");
                b--;

            }

            if (b == 0) {
                ListViewStatistica.getItems().add("\n");
            }


            ListViewStatistica.getItems().add("Media:");

            while (n > 0) {

                ListViewStatistica.getItems().add("+");
                n--;

            }

            if (n == 0) {
                ListViewStatistica.getItems().add("\n");
            }

            ListViewStatistica.getItems().add("Alta :");

            while (a > 0) {

                ListViewStatistica.getItems().add("+");
                a--;

            }

            if (a == 0) {
                ListViewStatistica.getItems().add("\n");
            }
            return;
        }
        if(choiceStaticstiche.getValue().equals("Peso")) {
            Double resultx = 0.00;
            double maxx = MIN_VALUE;
            double minx = MAX_VALUE;
            int ix = 0;

            for (Record.Visita v : lista) {
                if (v.getValues().containsKey(PESO)) {
                    ix++;
                    Double peso = (Double) v.getValue(Parametro.PESO);
                    resultx += peso;
                    maxx = Math.max(maxx, peso);
                    minx = Math.min(minx, peso);
                }
            }
            resultx = resultx / ix;
            String strx = "il paziente " + control.getId() + " hai seguenti pesi \n" + "minimo :" + minx + "\nmassimo :" + maxx + "\nper una media di :" + resultx;
            ListViewStatistica.getItems().add(strx);
        }
        if(choiceStaticstiche.getValue().equals("Capacità polmonare")) {
                int q = 0;
                int w = 0;
                int e = 0;

                for (Record.Visita v : lista) {
                    if (v.getValues().containsKey(CAPACITAPOLMONARE)){
                        if (v.getValue(CAPACITAPOLMONARE).equals("BASSA")) q++;

                        else if (v.getValue(CAPACITAPOLMONARE).equals("MEDIA")) {
                            w++;

                        } else if (v.getValue(CAPACITAPOLMONARE).equals("ALTA")) e++;
                    }
                }
            ListViewStatistica.getItems().add(control.getId() + " ha avuto le seguenti capacita polmonari ");
            ListViewStatistica.getItems().add("Bassa:");

                while (q > 0) {

                    ListViewStatistica.getItems().add("+");
                    q--;

                }

                if (q == 0) {
                    ListViewStatistica.getItems().add("\n");
                }

            ListViewStatistica.getItems().add("Media:");

                while (w > 0) {

                    ListViewStatistica.getItems().add("+");
                    w--;

                }

                if (w == 0) {
                    ListViewStatistica.getItems().add("\n");
                }

            ListViewStatistica.getItems().add("Alta :");

                while (e > 0) {

                    ListViewStatistica.getItems().add("+");
                    e--;

                }

                if (e == 0) {
                    ListViewStatistica.getItems().add("\n");
                }

        }




    }


}
