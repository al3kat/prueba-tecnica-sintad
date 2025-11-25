package pe.sintad.aletest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.sintad.aletest.entity.Producto;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto,Integer> {

    @Query("""
    SELECT p FROM Producto p
     JOIN FETCH p.categoria
     JOIN FETCH p.proveedor
    WHERE ( COALESCE(:nombre, '') = '' OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%')) )
      AND (:categoriaId IS NULL OR p.categoria.id = :categoriaId)
      AND (:proveedorId IS NULL OR p.proveedor.id = :proveedorId)
      AND (:minPrecio IS NULL OR p.precio >= :minPrecio)
      AND (:maxPrecio IS NULL OR p.precio <= :maxPrecio)
""")
    List<Producto> filtrar(
            @Param("nombre") String nombre,
            @Param("categoriaId") Integer categoriaId,
            @Param("proveedorId") Integer proveedorId,
            @Param("minPrecio") Double minPrecio,
            @Param("maxPrecio") Double maxPrecio
    );
}
