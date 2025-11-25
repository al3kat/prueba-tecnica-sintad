package pe.sintad.aletest.exception;

public class ErrorNegocioException extends RuntimeException {
    public ErrorNegocioException(String mensaje) {
        super(mensaje);
    }
}
