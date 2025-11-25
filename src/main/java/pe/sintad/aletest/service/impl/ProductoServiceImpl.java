package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.sintad.aletest.dto.request.ProductoRequestDto;
import pe.sintad.aletest.dto.response.ProductoResponseDto;
import pe.sintad.aletest.entity.Categoria;
import pe.sintad.aletest.entity.Producto;
import pe.sintad.aletest.entity.Proveedor;
import pe.sintad.aletest.exception.ErrorNegocioException;
import pe.sintad.aletest.repository.CategoriaRepository;
import pe.sintad.aletest.repository.ProductoRepository;
import pe.sintad.aletest.repository.ProveedorRepository;
import pe.sintad.aletest.service.ProductoService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {


    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProveedorRepository proveedorRepository;

    @Override
    public ProductoResponseDto get(Integer id) {
        Producto producto = getProducto(id);

        return ProductoResponseDto.fromEntity(producto);
    }

    private Producto getProducto(Integer id) {
        Optional<Producto> productoOptional = productoRepository.findById(id);
        if (productoOptional.isEmpty()) {
            throw new ErrorNegocioException("Producto no encontrado");
        }
        return productoOptional.get();
    }


    @Override
    public List<ProductoResponseDto> getAll() {
        List<Producto> listaProductos = productoRepository.findAll();
        List<ProductoResponseDto> responses = new ArrayList<>();
        for (Producto producto : listaProductos) {
            var response = ProductoResponseDto.fromEntity(producto);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public ProductoResponseDto insert(ProductoRequestDto request) {

        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new ErrorNegocioException("Categoria no existe"));

        Proveedor proveedor = proveedorRepository.findById(request.getProveedorId())
                        .orElseThrow(() -> new ErrorNegocioException("Proveedor no existe"));

        Producto producto = request.toEntity(categoria, proveedor);

        Producto productoSaved = productoRepository.save(producto);
        return ProductoResponseDto.fromEntity(productoSaved);

    }

    @Override
    public ProductoResponseDto update(Integer id, ProductoRequestDto request) {


        Categoria categoria = categoriaRepository.findById(request.getCategoriaId())
                .orElseThrow(() -> new ErrorNegocioException("Categoria no existe"));
        Proveedor proveedor = proveedorRepository.findById(request.getProveedorId())
                .orElseThrow(() -> new ErrorNegocioException("Proveedor no existe"));

        Producto producto = request.toEntity(categoria, proveedor);
        producto.setId(id);

        Producto productoSaved = productoRepository.save(producto);
        return ProductoResponseDto.fromEntity(productoSaved);
    }

    @Override
    public void delete(Integer id) {
        if (!productoRepository.existsById(id)) {
            throw new ErrorNegocioException("El producto no existe");
        }
        productoRepository.deleteById(id);
    }

    @Override
    public List<ProductoResponseDto> getAllFiltro(String nombreProducto, Integer categoriaId, Integer proveedorId, Double minPrecio, Double maxPrecio) {
        return productoRepository.filtrar(nombreProducto, categoriaId, proveedorId, minPrecio, maxPrecio)
                .stream()
                .map(ProductoResponseDto::fromEntity)
                .toList();
    }
}



