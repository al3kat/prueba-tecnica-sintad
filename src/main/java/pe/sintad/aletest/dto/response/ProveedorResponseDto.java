package pe.sintad.aletest.dto.response;

import lombok.Data;
import pe.sintad.aletest.entity.Proveedor;

@Data
public class ProveedorResponseDto {
    private Integer id;
    private String nombre;
    private String contacto;

    public static ProveedorResponseDto fromEntity(Proveedor proveedor){
        ProveedorResponseDto response = new ProveedorResponseDto();
        response.setId(proveedor.getId());
        response.setNombre(proveedor.getNombre());
        response.setContacto(proveedor.getContacto());
        return response;
    }
}
