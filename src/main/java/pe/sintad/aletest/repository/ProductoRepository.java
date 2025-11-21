package pe.sintad.aletest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.sintad.aletest.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto,Integer> {
}
