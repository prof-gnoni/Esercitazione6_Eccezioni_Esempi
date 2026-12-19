package it.levi.eccezioni;

import it.levi.eccezioni.libro.Libro;

import java.util.InputMismatchException;
import java.util.Scanner;

// Teoria: tabella "Le eccezioni più comuni".
// Ogni blocco provoca un'eccezione, la cattura e ne stampa il messaggio.
public class MainEccezioniComuni {
    public static void main(String[] args) {
        // ArithmeticException: divisione intera per zero
        try {
            int x = 10 / 0;
            System.out.println(x);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }

        // InputMismatchException: lo Scanner aspetta un numero e riceve un testo
        // (qui lo Scanner legge dalla stringa "ciao" invece che dalla tastiera)
        try {
            Scanner in = new Scanner("ciao");
            int n = in.nextInt();
            System.out.println(n);
        } catch (InputMismatchException e) {
            System.out.println("InputMismatchException: lo Scanner voleva un numero");
        }

        // NumberFormatException: un testo non si può convertire in numero
        try {
            int n = Integer.parseInt("dodici");
            System.out.println(n);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException: " + e.getMessage());
        }

        // ArrayIndexOutOfBoundsException: posizione inesistente in un array
        try {
            String[] libreria = {"I promessi sposi", "Il barone rampante", "Il fu Mattia Pascal"};
            System.out.println(libreria[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException: " + e.getMessage());
        }

        // NullPointerException: il riferimento non punta a nessun oggetto
        try {
            Libro l = null;
            l.visualizza();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: il libro non esiste (vale null)");
        }
    }
}
