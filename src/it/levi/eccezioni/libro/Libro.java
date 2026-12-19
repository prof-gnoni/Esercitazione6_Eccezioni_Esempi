package it.levi.eccezioni.libro;

// Teoria: "Lanciare un'eccezione: throw nei setter" e "Una checked: il compilatore ti obbliga".
public class Libro {
    private String titolo;
    private String autore;
    private int pagine;
    private double prezzo;
    private boolean prestato;

    // Il costruttore usa i setter: un dato sbagliato blocca il costruttore
    // e l'oggetto non viene creato.
    public Libro(String titolo, String autore, int pagine, double prezzo) {
        setTitolo(titolo);
        setAutore(autore);
        setPagine(pagine);
        setPrezzo(prezzo);
        prestato = false;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getAutore() {
        return autore;
    }

    public int getPagine() {
        return pagine;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public boolean isPrestato() {
        return prestato;
    }

    // I setter restano void e non stampano: con un valore sbagliato lanciano un'eccezione
    public void setTitolo(String titolo) {
        if (titolo == null || titolo.isBlank()) {
            throw new IllegalArgumentException("Titolo non valido: \"" + titolo + "\"");
        }
        this.titolo = titolo;
    }

    public void setAutore(String autore) {
        if (autore == null || autore.isBlank()) {
            throw new IllegalArgumentException("Autore non valido: \"" + autore + "\"");
        }
        this.autore = autore;
    }

    public void setPagine(int pagine) {
        if (pagine <= 0) {
            throw new IllegalArgumentException("Pagine non valide: " + pagine);
        }
        this.pagine = pagine;                   // arrivo qui solo se il valore è valido
    }

    public void setPrezzo(double prezzo) {
        if (prezzo < 0) {
            throw new IllegalArgumentException("Prezzo non valido: " + prezzo);
        }
        this.prezzo = prezzo;
    }

    // throws: «attenzione, posso lanciarla». È checked: chi chiama deve gestirla.
    public void presta() throws LibroGiaPrestatoException {
        if (prestato) {
            throw new LibroGiaPrestatoException("Libro già in prestito: " + titolo);  // throw: la lancio adesso
        }
        prestato = true;
    }

    public void visualizza() {
        System.out.println(titolo + " di " + autore + " - " + pagine + " pagine - " + prezzo + " euro");
    }
}
