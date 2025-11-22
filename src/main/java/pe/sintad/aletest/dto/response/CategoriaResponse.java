package pe.sintad.aletest.dto.response;

import lombok.Data;
import pe.sintad.aletest.entity.Categoria;

@Data
public class CategoriaResponse {
    private String nombre;
    private String descripcion;

    public static CategoriaResponse fromEntity(Categoria categoria) {
        CategoriaResponse response = new CategoriaResponse();
        response.setNombre(categoria.getNombre());
        response.setDescripcion(categoria.getDescripcion());
        return response;
    }
}
