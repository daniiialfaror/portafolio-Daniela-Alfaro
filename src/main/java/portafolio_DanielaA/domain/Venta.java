package portafolio_DanielaA.domain;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import lombok.Data; import lombok.ToString; import lombok.EqualsAndHashCode;
@Data @Entity @Table(name="venta") public class Venta implements Serializable {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_venta") private Integer idVenta;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="id_factura",nullable=false) @ToString.Exclude @EqualsAndHashCode.Exclude private Factura factura;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="id_producto",nullable=false) private Producto producto;
 @Column(name="cantidad",nullable=false) private Integer cantidad;
 @Column(name="precio",precision=12,scale=2,nullable=false) private BigDecimal precio;
}
