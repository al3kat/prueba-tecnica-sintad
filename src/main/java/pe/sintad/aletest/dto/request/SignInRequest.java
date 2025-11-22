package pe.sintad.aletest.dto.request;

import lombok.Data;

@Data
public class SignInRequest {
    private String usuario;
    private String clave;
}
