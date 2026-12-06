package portafolio_DanielaA.domain;
import java.io.Serializable; import java.math.BigDecimal; import lombok.Data;
/** Elemento del carrito de compras almacenado en sesión. */
@Data public class Item implements Serializable {private static final long serialVersionUID=1L; private Producto producto; private int cantidad; public Item(Producto producto,int cantidad){this.producto=producto;this.cantidad=cantidad;} public BigDecimal getSubtotal(){return producto.getPrecio().multiply(BigDecimal.valueOf(cantidad));}}
