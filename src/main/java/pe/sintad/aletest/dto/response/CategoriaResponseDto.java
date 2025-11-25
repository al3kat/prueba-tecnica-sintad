package pe.sintad.aletest.dto.response;

import lombok.Data;
import pe.sintad.aletest.entity.Categoria;

@Data
public class CategoriaResponseDto {
    private Integer id;
    private String nombre;
    private String descripcion;

    public static CategoriaResponseDto fromEntity(Categoria categoria) {
        CategoriaResponseDto response = new CategoriaResponseDto();
        response.setId(categoria.getId());
        response.setNombre(categoria.getNombre());
        response.setDescripcion(categoria.getDescripcion());
        return response;
    }
}
