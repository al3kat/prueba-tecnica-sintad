package pe.sintad.aletest.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Entity
@Data
@Table(name = "proveedores")
public class Proveedor implements Serializable {

    @Id
    @SequenceGenerator(
            name = "proveedor_seq",
            sequenceName = "proveedor_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "proveedor_seq")
    private Integer id;
    private String nombre;
    private String contacto;
}
