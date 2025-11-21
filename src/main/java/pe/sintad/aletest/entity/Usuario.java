package pe.sintad.aletest.entity;

import jakarta.persistence.Entity;

@Entity
public class Usuario {
    private Integer id;
    private String nombre;
    private String usuario;
    private String claveEncriptada;
    private String rol;

}
