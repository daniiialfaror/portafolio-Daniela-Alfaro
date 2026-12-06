/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package portafolio_DanielaA.repository;

/**
 *
 * @author dania
 */
import portafolio_DanielaA.domain.Producto;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByActivoTrue();

    List<Producto> findByCategoria_IdCategoria(Integer idCategoria);

    List<Producto> findByPrecioBetweenOrderByPrecioAsc(java.math.BigDecimal minimo, java.math.BigDecimal maximo);

    List<Producto> findByActivoTrueOrderByPrecioAsc();

    @Query("SELECT p FROM Producto p WHERE p.precio BETWEEN :minimo AND :maximo ORDER BY p.precio ASC")
    List<Producto> consultarPorPrecioJPQL(@Param("minimo") BigDecimal minimo, @Param("maximo") BigDecimal maximo);

    @Query(value = "SELECT * FROM producto WHERE precio BETWEEN :minimo AND :maximo ORDER BY precio ASC", nativeQuery = true)
    List<Producto> consultarPorPrecioSQL(@Param("minimo") BigDecimal minimo, @Param("maximo") BigDecimal maximo);
}
