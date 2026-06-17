package upo20049427.trialapp2_0.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

/**
 * La classe visita è composta da data della visita e i valori dei parametri del paziente visitato
 *
 *
 */
public class Visita2 implements Serializable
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
    public Visita2(LocalDate data) {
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
