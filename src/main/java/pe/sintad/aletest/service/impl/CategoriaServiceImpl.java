package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.sintad.aletest.dto.request.CategoriaRequest;
import pe.sintad.aletest.dto.response.CategoriaResponse;
import pe.sintad.aletest.entity.Categoria;
import pe.sintad.aletest.repository.CategoriaRepository;
import pe.sintad.aletest.service.CategoriaService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repository;

    @Override
    public CategoriaResponse get(Integer id) {
        Categoria categoria = getCategoria(id);

        return CategoriaResponse.fromEntity(categoria);
    }

    private Categoria getCategoria(Integer id) {
        Optional<Categoria> categoriaOptional = repository.findById(id);
        if (categoriaOptional.isEmpty()) {
            throw new IllegalStateException("Categoria no encontrada");
        }
        return categoriaOptional.get();
    }

    @Override
    public List<CategoriaResponse> getAll() {
        List<Categoria> listaCategorias = repository.findAll();
        List<CategoriaResponse> responses = new ArrayList<>();
        for (Categoria categoria : listaCategorias) {
            var response = CategoriaResponse.fromEntity(categoria);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public CategoriaResponse insert(CategoriaRequest request) {

        Categoria categoria = request.toEntity();

        Categoria categoriaSaved = repository.save(categoria);
        return CategoriaResponse.fromEntity(categoriaSaved);
    }

    @Override
    public CategoriaResponse update(Integer id, CategoriaRequest request) {
        Categoria categoria = request.toEntity();
        categoria.setId(id);
        Categoria categoriaSaved = repository.save(categoria);
        return CategoriaResponse.fromEntity(categoriaSaved);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}