package exception;

public class ListaUsuariosVaziaException extends RuntimeException {
    public ListaUsuariosVaziaException(String message) {
        super(message);
    }
}
