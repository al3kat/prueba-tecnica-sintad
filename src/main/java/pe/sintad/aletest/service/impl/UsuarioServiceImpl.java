package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pe.sintad.aletest.entity.Usuario;
import pe.sintad.aletest.repository.UsuarioRepository;
import pe.sintad.aletest.service.UsuarioService;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<Usuario> usuarioOptional = repository.findByUsuario(username);
        if (usuarioOptional.isEmpty()) {
            throw new IllegalStateException("USUARIO NO ENCONTRADO");
        }
        return usuarioOptional.get();
    }
}
