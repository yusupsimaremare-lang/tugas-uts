// File: DeadAgentException.java
// Kategori: Custom Exception

public class DeadAgentException extends Exception {
    // Constructor untuk mengirim pesan error kustom saat agen gugur
    public DeadAgentException(String message) {
        super(message);
    }
}