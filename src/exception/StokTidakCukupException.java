package exception;

/**
 * Custom Exception
 * Dilempar ketika stok obat tidak mencukupi
 */
public class StokTidakCukupException extends Exception {
    public StokTidakCukupException(String message) {
        super(message);
    }
}
