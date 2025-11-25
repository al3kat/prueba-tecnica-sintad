package pe.sintad.aletest.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import pe.sintad.aletest.entity.Proveedor;

@Data
public class ProveedorRequestDto {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El contacto es obligatorio")
    private String contacto;

    public Proveedor toEntity() {
        Proveedor proveedor = new Proveedor();
        proveedor.setNombre(nombre);
        proveedor.setContacto(contacto);
        return proveedor;
    }
}
