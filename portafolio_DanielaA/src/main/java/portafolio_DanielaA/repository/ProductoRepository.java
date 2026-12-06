/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package portafolio_DanielaA.repository;

/**
 *
 * @author dania
 */
import java.math.BigDecimal;
import java.util.List;
import portafolio_DanielaA.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    // Consultar productos activos
    List<Producto> findByActivoTrue();

    // Consultar productos por categoría
    List<Producto> findByCategoria_IdCategoria(Integer idCategoria);

    // Semana 8: consulta derivada por rango de precio
    List<Producto> findByPrecioBetweenOrderByPrecioAsc(
            BigDecimal precioMin,
            BigDecimal precioMax);

    // Semana 8: consulta JPQL por rango de precio
    @Query("SELECT p FROM Producto p "
            + "WHERE p.precio BETWEEN :precioMin AND :precioMax "
            + "ORDER BY p.precio ASC")
    List<Producto> consultaJPQLPorPrecio(
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax);

    // Semana 8: consulta SQL nativa por rango de precio
    @Query(value = "SELECT * FROM producto "
            + "WHERE precio BETWEEN :precioMin AND :precioMax "
            + "ORDER BY precio ASC",
            nativeQuery = true)
    List<Producto> consultaSQLPorPrecio(
            @Param("precioMin") BigDecimal precioMin,
            @Param("precioMax") BigDecimal precioMax);

}
