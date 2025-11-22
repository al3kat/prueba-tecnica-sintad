package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.sintad.aletest.dto.request.ProveedorRequest;
import pe.sintad.aletest.dto.response.ProveedorResponse;
import pe.sintad.aletest.entity.Proveedor;
import pe.sintad.aletest.repository.ProveedorRepository;
import pe.sintad.aletest.service.ProveedorService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class  ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository repository;

    @Override
    public ProveedorResponse get(Integer id) {
        Proveedor proveedor = getProveedor(id);

        return ProveedorResponse.fromEntity(proveedor);
    }

    private Proveedor getProveedor(Integer id){
        Optional<Proveedor> proveedorOptional = repository.findById(id);
        if (proveedorOptional.isEmpty()){
            throw new IllegalStateException("Proveedor no encontrado");
        }
        return proveedorOptional.get();
    }

    @Override
    public List<ProveedorResponse> getAll() {
        List<Proveedor> listaProveedores = repository.findAll();
        List<ProveedorResponse> responses = new ArrayList<>();
        for (Proveedor proveedor : listaProveedores){
            var response = ProveedorResponse.fromEntity(proveedor);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public ProveedorResponse insert(ProveedorRequest request) {

        Proveedor proveedor = request.toEntity();

        Proveedor proveedorSaved = repository.save(proveedor);
        return ProveedorResponse.fromEntity(proveedorSaved);
    }

    @Override
    public ProveedorResponse update(Integer id, ProveedorRequest request) {
        Proveedor proveedor = request.toEntity();
        proveedor.setId(id);
        Proveedor proveedorSaved = repository.save(proveedor);
        return ProveedorResponse.fromEntity(proveedorSaved);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}