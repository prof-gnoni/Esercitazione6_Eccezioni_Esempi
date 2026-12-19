package it.levi.eccezioni;

import java.util.InputMismatchException;
import java.util.Scanner;

// Teoria: "Leggere il messaggio di errore".
// Esegui e inserisci 0 come divisore: il programma si interrompe alla riga 14.
public class MainDivisione {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            System.out.print("Dividendo: ");
            int a = in.nextInt();
            System.out.print("Divisore: ");
            int b = in.nextInt();
            int risultato = a / b;                     // con b = 0 qui arriva ArithmeticException
            System.out.println("Risultato: " + risultato);
        } catch (InputMismatchException | ArithmeticException pippo) {
            System.out.println("E' successo un problema nell'esecuzione della richiesta");
        }

        System.out.println("Fine del programma."); // con b = 0 non viene mai stampata
    }
}
