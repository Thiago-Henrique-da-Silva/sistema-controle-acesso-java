package exception;

public class UsuarioJaLogadoException extends RuntimeException {
    public UsuarioJaLogadoException(String message) {
        super(message);
    }
}
