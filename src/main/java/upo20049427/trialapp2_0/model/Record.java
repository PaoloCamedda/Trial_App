package upo20049427.trialapp2_0.model;


import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;

import static upo20049427.trialapp2_0.model.MioTrial.*;


/**
 * La classe record è composta da un id,anno di nascita e data registrazione dei pazienti e le loro visite
 *
 */
public class Record implements Serializable
{
    static Scanner tastiera = new Scanner(System.in);
    private static Set<String> ids;

    static
    {
        ids =  caricaDaFileids( MioTrial.getFilePathDataids());
    }
    /**
     * varaibaile dove viene salvato l'id di ogni paziente
     */
    protected String id;
    /**
     * annoNascita è una variabile di tipo LocalDate che slava la data di nascita di ogni paziente
     */
    protected LocalDate annoNascita;

    /**
     * registrazione è una variabile di tipo LocalDate che slava la data di registroziane ,per una visita, di ogni paziente
     */
    protected LocalDate registrazione;
    /**
     * visite è una lista di tutte le visite che un paziente esegue
     */
    protected List<Visita> visite;

    /**
     * é un costruttore della classe Record
     * @param id del paziente
     * @param annoNascita del paziente
     * @param registrazione del paziente
     */
    public Record(String id, LocalDate annoNascita, LocalDate registrazione)
    {
        if(ids.contains(id)) throw new IllegalArgumentException(id + " id gia presente error");
        this.id=id;
        this.annoNascita=annoNascita;
        this.registrazione=registrazione;
        this.visite=new LinkedList<Visita>();
        ids.add(id);
    }

    /**
     * Record con 2 parametri genera automaticamente un id numerico tra 1000-9999 univoco
     *
     * @param annoNascita e il parametro che indica quando è nato un pazziente
     * @param registrazione e il parametro che indica la data di registrazione
     */
    public Record(LocalDate annoNascita, LocalDate registrazione)
    {

        boolean loop= false;

        do
        {

            Random ran = new Random();
            int x = ran.nextInt(8999) + 1000;
            loop=true;
            id = String.valueOf(x);

            if(ids.contains(id)) loop=false;

        }while(!loop);

        this.annoNascita=annoNascita;
        this.registrazione=registrazione;
        this.visite=new LinkedList<Visita>();
        ids.add(id);
    }

    public static class Visita implements Serializable
    {
        /**
         * mappa di parametri per una visita
         */
        Map<Parametro,Object>values = new HashMap<>();
        /**
         * data della visita di un paziente
         */
        protected LocalDate data;

        /**
         * costruttore visita
         * @param data da inserire
         */
        public Visita(LocalDate data) {
            this.data = data;
            this.values = new HashMap<>();
        }

        /**
         * setta il valore per il parametro scelto
         * @param parametro tipo di parametro scelto
         * @param valore da inserire
         */

        public void aggiungiValues(Parametro parametro, Object valore) {

            if (parametro != null && valore != null) {

                if ("numeric".equals(parametro.getType()) || "scalar".equals(parametro.getType()))
                {
                    values.put(parametro, valore);
                }
                else
                {
                    System.out.println("Tipo di parametro non supportato parametro non inserito");
                }
            }
        }

        /**
         * setta i valori
         * @param values da settare
         */
        public void setValues(Map<Parametro, Object> values) {
            this.values = values;
        }

        /**
         * ritorna i valori di un parametro
         * @param parametro scelto
         * @return valore
         */
        public Object getValue(Parametro parametro) {
            return values.get(parametro);
        }

        /**
         * ritorna tutti i valori
         * @return valori
         */
        public Map<Parametro, Object> getValues() {
            return values;
        }

        /**
         * ritorna la data di una visita
         * @return data
         */
        public LocalDate getData() {
            return data;
        }

        @Override
        public String toString(){
            String stringa = " \n\t Data: " +this.data + "\n\t Peso: " + getValue(Parametro.PESO)+ "\n \t temperatura: "+ getValue(Parametro.TMP)+ "\n\t Pressione: " + getValue(Parametro.PRESSIONE)+ "\n\t Capacita polmonare: " + getValue(Parametro.CAPACITAPOLMONARE);

            return stringa;

        }

    }

    /**
     * getNascita ritorna il valore della data di nasciata di un paziente
     * @return anno di nascita del paziente
     */
    public LocalDate getNascita(){
        return this.annoNascita;
    }

    /**
     * getId
     * @return restituisce la stringa con l'id del paziente
     */
    public String getId(){
        return this.id;
    }

    /**
     * addVisita aggiunge una visita alla lista di visite di un paziente
     *
     * @param v e la visita gia compilata di un paziente
     */
    public void addVisita(Visita v ){
        this.visite.add(v);
    }

    /**
     * ritorna la data di registrazione di un paziente
     * @return data
     */
    public LocalDate getRegistrazione() {
        return registrazione;
    }

    /**
     * Restituisce tutte le visite di un paziente
     * @return lista di visite di un paziente
     */
    public List<Visita> getVisite()
    {

        List<Visita> list = new LinkedList<>();

        for(Visita v : this.visite)
        {

            list.add(v);

        }

        return list;

    }


    /**
     *
     * @param parametro
     * @return
     */
    public List<Visita> getVisiteByParameter(Parametro parametro)
    {

        List<Visita> result = new ArrayList<>();

        for(Visita v : this.visite)
        {

            if (v.getValues().containsKey(parametro)) {
                // Verifica se il valore associato al parametro è diverso da null
                Object valoreParametro = v.getValue(parametro);
                if (valoreParametro != null) {
                    result.add(v);
                }

            }
        }
        return result;
    }

    /**
     * Elimina la visita selezionata
     * @param v visita da eliminare
     */
    public void deleteVisita(Visita v)
    {

        this.visite.remove(v);

    }

    /**
     * ritorna il set di nomi dei pazienti registrati
     * @return
     */
    public static Set<String> getIds() {
        return ids;
    }

    /**
     *Questo metodo prmette di modificare un id
     *
     * @param id è l'id da modificare
     */
    public void setid(String id)
    {

        if((ids.contains(id))||(id==null)) throw new IllegalArgumentException("il gia presente error");
        this.id=id;
        ids.add(id);

    }



    /**
     * rimuove un id dal set in modo che se un paziente e dimesso possa essere nuovamente inserito
     * @param p del paziente da rimuovere da ids
     */
    public static void removeSetId(Record p){
        ids.remove(p.getId());
    }

    /**
     * Override di toString permette di stampare i dati di un paziente ordinatamente
     *
     * @return ritorna null
     */
    @Override
    public String toString(){
        String stringa = " ID: " +this.id + "\n Anno di nascita: " + this.annoNascita+ "\n Data di registrazione: "+ this.registrazione+"\n\n";

        return stringa;

    }


}