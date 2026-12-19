package it.levi.eccezioni.libro;

// Teoria: "Checked e unchecked". Nel main si cattura e si avvisa l'utente.
public class MainLibro {
    public static void main(String[] args) {
        Libro libro = new Libro("Il barone rampante", "Italo Calvino", 280, 12.50);
        libro.visualizza();

        // 1. Una unchecked: compila anche senza try/catch, la catturiamo noi
        try {
            libro.setPagine(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Errore: " + e.getMessage());
        }
        System.out.println("Pagine rimaste: " + libro.getPagine());   // ancora 280

        // 2. Un dato sbagliato nel costruttore: l'oggetto non viene creato
        Libro vuoto = null;
        try {
            vuoto = new Libro("", "Anonimo", 100, 5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Errore: " + e.getMessage());
        }
        System.out.println("Il libro senza titolo esiste? " + (vuoto != null));

        // 3. Una checked: senza try/catch il programma non compila.
        // Togli il commento alla riga sotto per vedere l'errore:
        // libro.presta();   // error: unreported exception LibroGiaPrestatoException;
        //                   //        must be caught or declared to be thrown
        try {
            libro.presta();
            System.out.println("Prestito registrato.");
            libro.presta();                         // seconda volta: eccezione
            System.out.println("Questa riga non viene eseguita.");
        } catch (LibroGiaPrestatoException e) {
            System.out.println("Prestito rifiutato: " + e.getMessage());
        }
    }
}
