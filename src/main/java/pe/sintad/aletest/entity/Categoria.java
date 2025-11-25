package pe.sintad.aletest.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Entity
@Data
@Table(name = "categorias")
public class Categoria implements Serializable {
    @Id
    @SequenceGenerator(
            name = "categoria_seq",
            sequenceName = "categoria_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "categoria_seq")
    private Integer id;
    private String nombre;
    private String descripcion;

}
