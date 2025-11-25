package pe.sintad.aletest.dto.response;

import lombok.Data;
import pe.sintad.aletest.entity.Producto;

@Data
public class ProductoResponseDto {
    private Integer id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private CategoriaResponseDto categoria;
    private ProveedorResponseDto proveedor;

    public static ProductoResponseDto fromEntity(Producto producto){
        ProductoResponseDto response = new ProductoResponseDto();
        response.setId(producto.getId());
        response.setNombre(producto.getNombre());
        response.setDescripcion(producto.getDescripcion());
        response.setPrecio(producto.getPrecio());
        response.setStock(producto.getStock());
        response.setCategoria(CategoriaResponseDto.fromEntity(producto.getCategoria()));
        response.setProveedor(ProveedorResponseDto.fromEntity(producto.getProveedor()));
        return response;
    }
}
