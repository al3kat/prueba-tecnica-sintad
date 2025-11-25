package pe.sintad.aletest.service;
import pe.sintad.aletest.dto.request.ProductoRequestDto;
import pe.sintad.aletest.dto.response.ProductoResponseDto;

import java.util.List;

public interface ProductoService extends BaseService<ProductoRequestDto, ProductoResponseDto>{
    List<ProductoResponseDto> getAllFiltro(String nombreProducto, Integer categoriaId, Integer proveedorId, Double minPrecio, Double maxPrecio);
}
