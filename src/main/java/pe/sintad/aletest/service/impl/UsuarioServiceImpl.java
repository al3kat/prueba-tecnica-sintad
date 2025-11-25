package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.sintad.aletest.entity.Usuario;
import pe.sintad.aletest.exception.ErrorNegocioException;
import pe.sintad.aletest.repository.UsuarioRepository;
import pe.sintad.aletest.service.UsuarioService;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) {
        Optional<Usuario> usuarioOptional = repository.findByUsuario(username);
        if (usuarioOptional.isEmpty()) {
            throw new ErrorNegocioException("USUARIO NO ENCONTRADO");
        }
        return usuarioOptional.get();
    }
}
