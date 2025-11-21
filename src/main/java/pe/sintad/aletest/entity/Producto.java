package pe.sintad.aletest.entity;

import jakarta.persistence.Entity;

@Entity
public class Producto {
    private Integer id;
    private String nombre;
    private String descripción;
    private Double precio;
    private Integer stock;
    private Categoria categoria;
    private Proveedor proveedor;




}
