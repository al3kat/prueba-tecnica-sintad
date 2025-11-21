package pe.sintad.aletest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.sintad.aletest.entity.Proveedor;

public interface ProveedorRepository extends JpaRepository<Proveedor,Integer> {
}
