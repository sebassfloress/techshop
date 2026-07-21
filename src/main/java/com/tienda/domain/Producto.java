package com.tienda.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

@Data
@Entity
@Table(name = "producto")
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;
    //private Integer idCategoria;  No se usa, porque ahora es parte del objeto categoria

    @Column(unique = true, nullable = false, length = 50)
    @NotNull(message="La descripción no puede estar vacia")
    @Size(max = 50, message="La descripcion no puede exceder 50 caracteres")
    private String descripcion;

    @Column(columnDefinition="TEXT")
    private String detalle;

    @Column(precision=12, scale=2)
    @NotNull(message = "El precio debe estar definico")
    @DecimalMin(value="0.00", inclusive=true, message="El precio no puede ser negativo")
    private BigDecimal precio;

    @NotNull(message = "Las existencias deben estar definidas")
    @Min(value=0, message="Las existencias no pueden estar en negativo")
    private Integer existencias;

    
    @Column(length = 1024)
    @Size(max = 1024)
    private String rutaImagen;

    private Boolean activo;
    
    //Relacion de Muchos a uno con la clase categoria
    @ManyToOne
    @JoinColumn(name = "id_categoria")
    private Categoria categoria;
}
