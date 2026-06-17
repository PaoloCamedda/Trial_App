package upo20049427.trialapp2_0.model;

/**
 * enum che definisce i tipi di parametri possibili
 */
public enum Parametro {
    TMP("numeric"),PESO("numeric"),PRESSIONE("scalar"),CAPACITAPOLMONARE("scalar");

    private final String type;
    private Scalari TipeScalare;

    /**
     * costruttore di un parametro
     * @param type
     */
    Parametro(String type) {
        this.type=type;
    }

    /**
     * ritorna il tipo di un parametro
     * @return tipo parametro
     */
    public String getType() {
        return type;
    }

    /**
     * ritorna il tipo di scalare
     * @return tipo scalare
     */
    public Scalari getValoreScalare() {
        return TipeScalare;
    }

    /**
     * setta il valore dello scalare
     * @param TipeScalare
     */
    public void setValoreScalare(Scalari TipeScalare) {
        this.TipeScalare = TipeScalare;
    }

}
