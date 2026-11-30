package it.unife;

public class Prodotto {
    protected int codice;
    protected String nome;
    protected String descrizione;
    protected float prezzo;
    protected Categoria categoria;

    public Prodotto(int codice, String nome, String descrizione, float prezzo, Categoria categoria) {
        this.codice = codice;
        this.nome = nome;
        this.descrizione = descrizione;
        this.prezzo = prezzo;
        this.categoria = categoria;
    }

    public int getCodice() {
        return codice;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public float getPrezzo() {
        return prezzo;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCodice(int codice) {
        this.codice = codice;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public void setPrezzo(float prezzo) {
        this.prezzo = prezzo;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
