package pe.sintad.aletest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import pe.sintad.aletest.dto.request.SignInRequest;
import pe.sintad.aletest.dto.request.SignUpRequest;
import pe.sintad.aletest.dto.response.SignInResponse;
import pe.sintad.aletest.entity.Usuario;
import pe.sintad.aletest.repository.UsuarioRepository;
import pe.sintad.aletest.security.JwtUtil;
import pe.sintad.aletest.service.AuthService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UsuarioRepository repository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;


    @Override
    public SignInResponse signin(SignInRequest request) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsuario(), request.getClave())
        );
        Usuario usuario = (Usuario) auth.getPrincipal();
        List<String> roles = usuario.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        return new SignInResponse(jwtUtil.generateToken(usuario.getUsuario(), roles));
    }

    @Override
    public void signup(SignUpRequest request) {
        Usuario usuario = new Usuario();
        usuario.setUsuario(request.getUsuario());
        usuario.setClaveEncriptada(passwordEncoder.encode(request.getClave()));
        usuario.setNombre(request.getNombre());
        usuario.setRol("USER");
        repository.save(usuario);
    }
}
