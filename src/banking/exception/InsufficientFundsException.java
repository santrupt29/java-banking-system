package banking.exception;

public class InsufficientFundsException extends RuntimeException {

	public static final long serialVersionUID = 1L;
    public InsufficientFundsException(String message) {
        super(message);
    }
}
