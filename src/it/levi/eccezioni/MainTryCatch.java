package it.levi.eccezioni;

// Teoria: "Gestire un'eccezione: try e catch".
public class MainTryCatch {
    public static void main(String[] args) {
        int a = 10;
        int b = 0;

        // 1. Il try/catch della teoria: l'errore viene gestito e il programma continua
        try {
            int risultato = a / b;                  // può lanciare ArithmeticException
            System.out.println("Risultato: " + risultato);
        } catch (ArithmeticException e) {
            System.out.println("Non si può dividere per zero!");
        }
        System.out.println("Il programma continua.");
        System.out.println();

        // 2. Alla prima eccezione si salta al catch giusto: le righe dopo nel try non partono
        try {
            System.out.println("Converto il testo in numero...");
            int numero = Integer.parseInt("dodici"); // qui arriva NumberFormatException
            System.out.println("Questa riga viene saltata: " + numero);
        } catch (ArithmeticException e) {
            System.out.println("Divisione per zero.");
        } catch (NumberFormatException e) {
            // e.getMessage() restituisce il messaggio dell'eccezione
            System.out.println("Numero non valido. Messaggio: " + e.getMessage());
        } finally {
            System.out.println("finally: eseguito sempre, con o senza eccezione.");
        }
    }
}
