package pe.sintad.aletest.dto.response;

import lombok.Data;
import pe.sintad.aletest.entity.Producto;

@Data
public class ProductoResponse {
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    private CategoriaResponse categoria;
    private ProveedorResponse proveedor;

    public static ProductoResponse fromEntity(Producto producto){
        ProductoResponse response = new ProductoResponse();
        response.setNombre(producto.getNombre());
        response.setDescripcion(producto.getDescripcion());
        response.setPrecio(producto.getPrecio());
        response.setStock(producto.getStock());
        response.setCategoria(CategoriaResponse.fromEntity(producto.getCategoria()));
        response.setProveedor(ProveedorResponse.fromEntity(producto.getProveedor()));
        return response;
    }
}
