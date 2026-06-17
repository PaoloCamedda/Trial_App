package upo20049427.trialapp2_0.model;


import java.io.*;
import java.time.LocalDate;
import java.util.*;

import static upo20049427.trialapp2_0.model.Parametro.*;
import static upo20049427.trialapp2_0.model.Record.getIds;

/**
 * Classe mio trial contiene tutte le funzione per gestire l'array di pazienti
 *
 *
 */
public class MioTrial
{


    /**
     * inziallizza un ArrayList di Record, per ogni nuovo paziente
     */

    public static String filePath = "pazienti.txt";
   public  static String filePathData = "pazientiData.DAT";
    protected static String filePathDataids = "pazientiDataids.DAT";
    public static ArrayList<Record> pazienti = new ArrayList<>();


    public static String getFilePathDataids() {
        return filePathDataids;
    }

    /**
     * costruttore della classe MioTrila
     * @param pazienti array dei pazienti ricoverati
     */
    public MioTrial(ArrayList<Record> pazienti)
    {
        this.pazienti= new ArrayList<Record>();
    }

    /**
     * Esce dall'applicazione salvando i file sia su file leggibili
     * si in formato .dat per salvare lo stato dell app
     */
    public static void esci()
    {
        salvaSuFile(pazienti, filePath);
        SalvaDati(filePathData);
        SalvaDatiids(filePathDataids);
        System.exit(0);
    }




    /**
     * ricerca un paziente nella collezione
     *
     * @param id parametro da trovare nell array di pazienti
     * @return ritorna il paziente con l'id selezionato
     */
    public static Record ricercaPaziente(String id)
    {

        Record result =null;

        for(Record p: pazienti)
        {
            if(p.id.equals(id)) return p;
        }
        return result;

    }



    /**
     * ritorna l intero array di pazienti
     * @return array pazienti
     */

    public ArrayList<Record> getPazienti() {
        return pazienti;
    }

    /**
     * Rimuove una visita attravero la data in cui e stata fatta
     * @param p id paziente alla quale rimuovre la visita
     * @param date della visita da rimuovere
     */
    public static void rimuviVisita(String p,LocalDate date)
    {
        Record control= ricercaPaziente(p);

        for(Record.Visita v : control.visite)
        {
            if(v.data.equals(date)) control.deleteVisita(v);
        }

    }

    /**
     * salva in chiato i pazienti in un file txt
     * @param pazienti array da slavare
     * @param filePath percorso dove vengono salvati
     */
    public static void salvaSuFile(ArrayList<Record> pazienti, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {



            for (Record paziente : pazienti) {

                writer.write("ID: " + paziente.getId() + "\n");
                writer.write("Anno di nascita: " + paziente.getNascita() + "\n");
                writer.write("Data di registrazione: " + paziente.registrazione + "\n");


                writer.write("Visite:\n");
                for (Record.Visita visita : paziente.getVisite()) {
                    writer.write("\tData: " + visita.data + "\n");
                    writer.write("\tTemperatura: " + visita.values.get(TMP) + "\n");
                    writer.write("\tPressione: " + visita.values.get(Parametro.PRESSIONE) + "\n");
                    writer.write("\tPeso: " + visita.values.get(Parametro.PESO) + "\n");
                    writer.write("\tCapacita_polmonare: " + visita.values.get(Parametro.CAPACITAPOLMONARE) + "\n");
                    writer.write("\n");

                }
                writer.write("\n");
            }

            System.out.println("Dati salvati con successo in chiaro file->> " + filePath);

        } catch (IOException e) {
            System.out.println("Errore durante il salvataggio del file in chiaro ");
        }
    }

    /**
     * salva il file .dat da cui ricostruira l array di pazzienti
     * @param filePathData percorso file
     */
    public static void SalvaDati(String filePathData){

        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(filePathData))) {

            objectOutputStream.writeObject(pazienti);

            System.out.println("Dati Array salvati con successo .DAT file ->> " + filePathData);

        } catch (IOException e) {
            System.out.println("Errore durante il salvataggio del file .DAT " );
        }
    }

    /**
     * salva i dati del set ids per ricostruirlo
     * @param filePathDataids percorso di salvataggio
     */
    public static void SalvaDatiids(String filePathDataids){

        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(filePathDataids))) {

            objectOutputStream.writeObject(getIds());

            System.out.println("Dati id salvati con successo .DAT file ->> " + filePathDataids);

        } catch (IOException e) {
            System.out.println("Errore durante il salvataggio del file .DAT " );
        }
    }

    /**
     * carica i file dell array per riprendere dall'ultima sessione
     * @param filePathData percorso dove trova il file
     * @return array caricato
     */

    public static ArrayList<Record>  caricaDaFile(String filePathData) {
        ArrayList<Record> paz= new ArrayList<>();

        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(filePathData))) {
            if(!filePathData.isEmpty())	paz = (ArrayList<Record>) objectInputStream.readObject();
            else paz = new ArrayList<>();


        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Errore durante il caricamento del file.DAT  " );

        }

        return paz;
    }

    /**
     * carica i file del set per riprendere dall'ultima sessione
     * @param filePathData percorso dove trova il file
     * @return set caricato
     */
    public static  Set<String> caricaDaFileids(String filePathData) {
        Set<String> paz= new HashSet<>();

        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(filePathData))) {
            if(!filePathData.isEmpty())	paz = ( HashSet<String>) objectInputStream.readObject();
            else paz = new HashSet<>();


        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Errore durante il caricamento del file.DAT  " );

        }

        return paz;
    }

    /**
     * ovveride di toString per l' array di pazienti ricoverati
     * @return ritorna null
     */

    @Override
    public String toString()
    {

        for(Record p :pazienti)
        {
            System.out.println(p);
        }
        return null;
    }
}



