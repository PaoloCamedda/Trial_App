package upo20049427.trialapp2_0.control;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

import static upo20049427.trialapp2_0.model.MioTrial.esci;
import static upo20049427.trialapp2_0.view.CercaPazienteNomeApplication.CercaPopUPNome;
import static upo20049427.trialapp2_0.view.CercaPazienteRangeApplication.InserimentoPopUPRange;
import static upo20049427.trialapp2_0.view.EliminaPazienteApplication.popUpEliminaPaziente;
import static upo20049427.trialapp2_0.view.EliminaVisitaApplication.popUpRimuoviVisita;
import static upo20049427.trialapp2_0.view.InserimentoApplication.InserimentoPopUP;
import static upo20049427.trialapp2_0.view.InserimentoVisitaApplication.InserimentoPopUPVisita;
import static upo20049427.trialapp2_0.view.RicercaRicoveriApplication.CercaPopUPRicoveri;
import static upo20049427.trialapp2_0.view.StampaRicoveriApplication.CreaPopUpStampa;
import static upo20049427.trialapp2_0.view.StatisticheVisitaApplication.StatisticaPopUPVisita;

public class mainController  {

    @FXML
    private Button buttonCercaPazienteId;

    @FXML
    private Button buttonCercaPazienteRange;

    @FXML
    private Button buttonChiusura;

    @FXML
    private Button buttonInserimentoPaziente;

    @FXML
    private Button buttonInserimentoVisita;

    @FXML
    private Button buttonRimuoviPaziente;

    @FXML
    private Button buttonRimuoviVisita;

    @FXML
    private Button buttonstatistica;

    @FXML
    private Pane paneMain;

    @FXML
    private Button buttonElencoricoveri;


    @FXML
    private Button bottonRic;

    @FXML
    void ActionCercaPazienteId(ActionEvent event) throws IOException {
        CercaPopUPNome();
    }

    @FXML
    void ActionChiusura(ActionEvent event) {
        esci();
    }

    @FXML
    void ActionInserimentoPaziente(ActionEvent event) throws IOException {
        InserimentoPopUP();
    }

    @FXML
    void ActionInserimentoVisita(ActionEvent event) throws IOException {
        InserimentoPopUPVisita();
    }

    @FXML
    void ActionRimuoviPaziente(ActionEvent event) throws IOException {
        popUpEliminaPaziente();
    }

    @FXML
    void ActionRimuoviVisita(ActionEvent event) throws IOException {
        popUpRimuoviVisita();
    }

    @FXML
    void ActionIdCercaPazienteRange(ActionEvent event) throws IOException {
        InserimentoPopUPRange();
    }

    @FXML
    void ActionStatisticheVisita(ActionEvent event) throws IOException {
        StatisticaPopUPVisita();
    }

    @FXML
    void ActionElencoRicoveri(ActionEvent event) throws IOException {
        CreaPopUpStampa();
    }

    @FXML
    void ActionRic(ActionEvent event) throws IOException {
        CercaPopUPRicoveri();
    }



}