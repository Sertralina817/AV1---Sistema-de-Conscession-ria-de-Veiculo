package exception;

public class AnoInvalidoException extends RuntimeException {
    public AnoInvalidoException(String mensagem) {
        super(mensagem);
    }
}