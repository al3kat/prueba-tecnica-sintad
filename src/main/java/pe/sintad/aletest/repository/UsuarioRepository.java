package pe.sintad.aletest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.sintad.aletest.entity.Usuario;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {
    Optional<Usuario> findByUsuario(String usuario);
}
