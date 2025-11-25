package pe.sintad.aletest;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import pe.sintad.aletest.entity.Usuario;
import pe.sintad.aletest.repository.UsuarioRepository;

@SpringBootApplication
@RequiredArgsConstructor
public class TestApplication implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

	public static void main(String[] args) {
		SpringApplication.run(TestApplication.class, args);
	}

    @Override
    public void run(String... args) {
        if (usuarioRepository.findByUsuario("admin").isEmpty()) {
            usuarioRepository.save(Usuario.builder()
                    .usuario("admin")
                    .nombre("Administrador")
                    .claveEncriptada(passwordEncoder.encode("admin"))
                    .rol("ADMIN")
                    .build());
        }
    }
}
