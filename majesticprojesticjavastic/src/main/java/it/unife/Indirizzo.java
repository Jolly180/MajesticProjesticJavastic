package it.unife;

public class Indirizzo {
    protected int civico;
    protected String via;
    protected int CAP;
    protected String citta;
    protected String provincia;

    public Indirizzo(int civico, String via, int CAP, String citta, String provincia) {
        this.civico = civico;
        this.via = via;
        this.CAP = CAP;
        this.citta = citta;
        this.provincia = provincia;
    }

    public int getCivico() {
        return civico;
    }

    public String getVia() {
        return via;
    }

    public int getCAP() {
        return CAP;
    }

    public String getCitta() {
        return citta;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setCivico(int civico) {
        this.civico = civico;
    }

    public void setVia(String via) {
        this.via = via;
    }

    public void setCAP(int cAP) {
        CAP = cAP;
    }

    public void setCitta(String citta) {
        this.citta = citta;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }
}
