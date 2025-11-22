package pe.sintad.aletest.dto.response;

import lombok.Data;
import pe.sintad.aletest.entity.Proveedor;

@Data
public class ProveedorResponse {
    private String nombre;
    private String contacto;

    public static ProveedorResponse fromEntity(Proveedor proveedor){
        ProveedorResponse response = new ProveedorResponse();
        response.setNombre(proveedor.getNombre());
        response.setContacto(proveedor.getContacto());
        return response;
    }
}
