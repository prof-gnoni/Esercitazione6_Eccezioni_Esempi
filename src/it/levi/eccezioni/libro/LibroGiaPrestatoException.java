package it.levi.eccezioni.libro;

// Teoria: "Creare una checked nostra".
// extends Exception la rende checked; con extends RuntimeException sarebbe unchecked.
public class LibroGiaPrestatoException extends Exception {
    public LibroGiaPrestatoException(String messaggio) {
        super(messaggio);
    }
}
