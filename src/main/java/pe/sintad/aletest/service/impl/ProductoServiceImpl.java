package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.sintad.aletest.dto.request.ProductoRequest;
import pe.sintad.aletest.dto.response.ProductoResponse;
import pe.sintad.aletest.entity.Producto;
import pe.sintad.aletest.repository.ProductoRepository;
import pe.sintad.aletest.service.ProductoService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {


    private final ProductoRepository repository;

    @Override
    public ProductoResponse get(Integer id) {
        Producto producto = getProducto(id);

        return ProductoResponse.fromEntity(producto);
    }

    private Producto getProducto(Integer id) {
        Optional<Producto> productoOptional = repository.findById(id);
        if (productoOptional.isEmpty()) {
            throw new IllegalStateException("Producto no encontrado");
        }
        return productoOptional.get();
    }


    @Override
    public List<ProductoResponse> getAll() {
        List<Producto> listaProductos = repository.findAll();
        List<ProductoResponse> responses = new ArrayList<>();
        for (Producto producto : listaProductos) {
            var response = ProductoResponse.fromEntity(producto);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public ProductoResponse insert(ProductoRequest request) {

        Producto producto = request.toEntity();

        Producto productoSaved = repository.save(producto);
        return ProductoResponse.fromEntity(productoSaved);

    }

    @Override
    public ProductoResponse update(Integer id, ProductoRequest request) {
        Producto producto = request.toEntity();
        producto.setId(id);
        Producto productoSaved = repository.save(producto);
        return ProductoResponse.fromEntity(productoSaved);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}



