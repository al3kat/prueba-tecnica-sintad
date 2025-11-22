package pe.sintad.aletest.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.List;


@Data
@Entity
@Table(name = "usuarios")
public class Usuario implements Serializable, UserDetails {

    @Id
    @SequenceGenerator(
            name = "usuario_seq",
            sequenceName = "usuario_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "usuario_seq")
    private Integer id;
    private String nombre;
    private String usuario;
    private String claveEncriptada;
    private String rol;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return rol != null
                ? List.of(new SimpleGrantedAuthority("ROLE_"+rol))
                : Collections.emptyList();
    }

    @Override
    public String getPassword() {
        return claveEncriptada;
    }

    @Override
    public String getUsername() {
        return usuario;
    }
}
