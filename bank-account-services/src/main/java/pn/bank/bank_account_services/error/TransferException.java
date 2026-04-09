package pn.bank.bank_account_services.error;

public class TransferException extends IllegalArgumentException {
    public TransferException(String message) {
        super(message);
    }
}
