package pe.sintad.aletest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.sintad.aletest.entity.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria,Integer> {
}
