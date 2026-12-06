/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.ToString;
import lombok.EqualsAndHashCode;

@Data
@Entity
@Table(name = "producto")
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Integer idProducto;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_categoria", nullable = false)
    @ToString.Exclude @EqualsAndHashCode.Exclude
    @NotNull
    private Categoria categoria;

    /** Campo de compatibilidad con el formulario de la Semana 5. */
    @Transient
    private Integer idCategoria;

    public Integer getIdCategoria() {
        return categoria != null ? categoria.getIdCategoria() : idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
        if (idCategoria == null) {
            this.categoria = null;
        } else {
            Categoria c = new Categoria();
            c.setIdCategoria(idCategoria);
            this.categoria = c;
        }
    }

    @NotBlank
    @Size(max = 50)
    @Column(name = "descripcion", nullable = false, unique = true, length = 50)
    private String descripcion;

    @Column(name = "detalle", columnDefinition = "TEXT")
    private String detalle;

    @DecimalMin(value = "0.0", inclusive = true)
    @Column(name = "precio", precision = 12, scale = 2)
    private BigDecimal precio;

    @Min(0)
    @Column(name = "existencias")
    private Integer existencias;

    @Size(max = 1024)
    @Column(name = "ruta_imagen", length = 1024)
    private String rutaImagen;

    @Column(name = "activo")
    private Boolean activo;

    @Column(name = "fecha_creacion", insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion", insertable = false, updatable = false)
    private LocalDateTime fechaModificacion;
}