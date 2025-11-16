package excecoes;

// Usamos RuntimeException para não forçar o "throws" em toda a assinatura (checked exception)
public class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException(String message) {
        super(message);
    }
}

