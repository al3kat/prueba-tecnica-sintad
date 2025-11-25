package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.sintad.aletest.dto.request.ProveedorRequestDto;
import pe.sintad.aletest.dto.response.ProveedorResponseDto;
import pe.sintad.aletest.entity.Proveedor;
import pe.sintad.aletest.exception.ErrorNegocioException;
import pe.sintad.aletest.repository.ProveedorRepository;
import pe.sintad.aletest.service.ProveedorService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class  ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    @Override
    public ProveedorResponseDto get(Integer id) {
        Proveedor proveedor = getProveedor(id);

        return ProveedorResponseDto.fromEntity(proveedor);
    }

    private Proveedor getProveedor(Integer id){
        Optional<Proveedor> proveedorOptional = proveedorRepository.findById(id);
        if (proveedorOptional.isEmpty()){
            throw new ErrorNegocioException("Proveedor no encontrado");
        }
        return proveedorOptional.get();
    }

    @Override
    public List<ProveedorResponseDto> getAll() {
        List<Proveedor> listaProveedores = proveedorRepository.findAll();
        List<ProveedorResponseDto> responses = new ArrayList<>();
        for (Proveedor proveedor : listaProveedores){
            var response = ProveedorResponseDto.fromEntity(proveedor);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public ProveedorResponseDto insert(ProveedorRequestDto request) {

        Proveedor proveedor = request.toEntity();

        Proveedor proveedorSaved = proveedorRepository.save(proveedor);
        return ProveedorResponseDto.fromEntity(proveedorSaved);
    }

    @Override
    public ProveedorResponseDto update(Integer id, ProveedorRequestDto request) {
        Proveedor proveedor = request.toEntity();
        proveedor.setId(id);
        Proveedor proveedorSaved = proveedorRepository.save(proveedor);
        return ProveedorResponseDto.fromEntity(proveedorSaved);
    }

    @Override
    public void delete(Integer id) {
        if (!proveedorRepository.existsById(id)) {
            throw new ErrorNegocioException("El proveedor no existe");
        }
        proveedorRepository.deleteById(id);
    }
}