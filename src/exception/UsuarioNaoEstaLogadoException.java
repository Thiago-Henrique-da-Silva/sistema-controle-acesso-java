package exception;

public class UsuarioNaoEstaLogadoException extends RuntimeException {
    public UsuarioNaoEstaLogadoException(String message) {
        super(message);
    }
}
