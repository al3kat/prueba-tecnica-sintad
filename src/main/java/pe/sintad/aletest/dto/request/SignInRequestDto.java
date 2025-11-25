package pe.sintad.aletest.dto.request;

import lombok.Data;

@Data
public class SignInRequestDto {
    private String usuario;
    private String clave;
}
