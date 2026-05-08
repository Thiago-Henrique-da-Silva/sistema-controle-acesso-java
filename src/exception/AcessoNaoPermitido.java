package exception;

public class AcessoNaoPermitido extends RuntimeException {
    public AcessoNaoPermitido(String message) {
        super(message);
    }
}
