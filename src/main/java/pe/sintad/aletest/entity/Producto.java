package pe.sintad.aletest.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;

@Entity
@Data
@Table(name = "productos")
public class Producto implements Serializable {
    @Id
    @SequenceGenerator(
            name = "producto_seq",
            sequenceName = "producto_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "producto_seq")
    private Integer id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private Integer stock;
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
    @ManyToOne
    @JoinColumn(name = "proveedor_id")
    private Proveedor proveedor;
}
