package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.sintad.aletest.dto.request.CategoriaRequestDto;
import pe.sintad.aletest.dto.response.CategoriaResponseDto;
import pe.sintad.aletest.entity.Categoria;
import pe.sintad.aletest.exception.ErrorNegocioException;
import pe.sintad.aletest.repository.CategoriaRepository;
import pe.sintad.aletest.service.CategoriaService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    @Override
    public CategoriaResponseDto get(Integer id) {
        Categoria categoria = getCategoria(id);

        return CategoriaResponseDto.fromEntity(categoria);
    }

    private Categoria getCategoria(Integer id) {
        Optional<Categoria> categoriaOptional = categoriaRepository.findById(id);
        if (categoriaOptional.isEmpty()) {
            throw new ErrorNegocioException("Categoria no encontrada");
        }
        return categoriaOptional.get();
    }

    @Override
    public List<CategoriaResponseDto> getAll() {
        List<Categoria> listaCategorias = categoriaRepository.findAll();
        List<CategoriaResponseDto> responses = new ArrayList<>();
        for (Categoria categoria : listaCategorias) {
            var response = CategoriaResponseDto.fromEntity(categoria);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public CategoriaResponseDto insert(CategoriaRequestDto request) {

        Categoria categoria = request.toEntity();
        Categoria categoriaSaved = categoriaRepository.save(categoria);
        return CategoriaResponseDto.fromEntity(categoriaSaved);
    }

    @Override
    public CategoriaResponseDto update(Integer id, CategoriaRequestDto request) {
        Categoria categoria = request.toEntity();
        categoria.setId(id);
        Categoria categoriaSaved = categoriaRepository.save(categoria);
        return CategoriaResponseDto.fromEntity(categoriaSaved);
    }

    @Override
    public void delete(Integer id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ErrorNegocioException("La categoria no existe");
        }
        categoriaRepository.deleteById(id);
    }
}