
package portafolio_DanielaA.domain;

import java.io.Serializable;
import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Item implements Serializable {

    private static final long serialVersionUID = 1L;

    // Referencia al producto cargado desde la base de datos
    private Producto producto;

    // Cantidad deseada por el usuario
    private int cantidad;

    // Precio del producto al momento de agregarlo al carrito
    private BigDecimal precioHistorico;

    // Calcula el subtotal
    public BigDecimal getSubTotal() {
        return precioHistorico.multiply(
                BigDecimal.valueOf(cantidad));
    }
}