package portafolio_DanielaA.domain;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.LocalDateTime; import java.util.*; import lombok.Data; import lombok.ToString; import lombok.EqualsAndHashCode;
@Data @Entity @Table(name="factura") public class Factura implements Serializable {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="id_factura") private Integer idFactura;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="id_usuario") private Usuario usuario;
 @Column(name="fecha") private LocalDateTime fecha=LocalDateTime.now();
 @Column(name="estado",length=20) private String estado="Activa";
 @Column(name="total",precision=12,scale=2) private BigDecimal total=BigDecimal.ZERO;
 @OneToMany(mappedBy="factura",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.LAZY) @ToString.Exclude @EqualsAndHashCode.Exclude private List<Venta> ventas=new ArrayList<>();
}
