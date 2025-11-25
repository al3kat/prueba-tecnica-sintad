package pe.sintad.aletest.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import pe.sintad.aletest.entity.Categoria;

@Data
public class CategoriaRequestDto {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "La descripción es obligatorio")
    private String descripcion;


    public Categoria toEntity() {
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        return categoria;
    }
}
