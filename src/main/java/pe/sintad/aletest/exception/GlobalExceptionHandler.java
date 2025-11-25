package pe.sintad.aletest.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pe.sintad.aletest.dto.ErrorDto;

import java.nio.file.AccessDeniedException;
import java.util.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({ErrorNegocioException.class})
    public ResponseEntity<ErrorDto> errorNegocio(ErrorNegocioException exception) {
        var errorDto = new ErrorDto();
        errorDto.setMensaje(exception.getMessage());
        errorDto.setDetalles(Collections.emptyList());
        errorDto.setCodigo(HttpStatus.INTERNAL_SERVER_ERROR.value());
        return ResponseEntity.internalServerError().body(errorDto);
    }

    @ExceptionHandler({AuthorizationDeniedException.class})
    public ResponseEntity<ErrorDto> errorNoAutorizado(Exception exception) {
        var errorDto = new ErrorDto();
        errorDto.setMensaje(exception.getMessage());
        errorDto.setDetalles(List.of("El usuario no cuenta con los permisos necesarios para esta operación"));
        errorDto.setCodigo(HttpStatus.FORBIDDEN.value());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(errorDto);
    }

    @ExceptionHandler({MethodArgumentNotValidException.class})
    public ResponseEntity<ErrorDto> errorValidacion(MethodArgumentNotValidException exception) {
        List<String> errors = new ArrayList<>();
        exception.getBindingResult().getAllErrors().forEach((error) -> {
            String errorMessage = error.getDefaultMessage();
            errors.add(errorMessage);
        });
        ErrorDto errorDto = ErrorDto.builder()
                .codigo(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .mensaje(exception.getMessage())
                .detalles(errors)
                .build();
        return ResponseEntity.internalServerError().body(errorDto);
    }
}
