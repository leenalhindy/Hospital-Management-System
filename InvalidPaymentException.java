package exception;

public class InvalidPaymentException extends Exception { // Checked Exception
    public InvalidPaymentException(String message) {
        super(message);
    }

}
