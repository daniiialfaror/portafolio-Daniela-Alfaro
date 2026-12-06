/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA.service;

/**
 *
 * @author dania
 */
import java.math.BigDecimal;
import java.util.List;
import portafolio_DanielaA.domain.Producto;
import portafolio_DanielaA.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @Transactional(readOnly = true)
    public List<Producto> getProductos(boolean activo) {

        if (activo) {
            return productoRepository.findByActivoTrue();
        }

        return productoRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Producto getProducto(Integer idProducto) {

        return productoRepository.findById(idProducto)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Producto no encontrado: " + idProducto));
    }

    @Transactional
    public void save(Producto producto) {

        productoRepository.save(producto);
    }

    @Transactional
    public void delete(Integer idProducto) {

        productoRepository.deleteById(idProducto);
    }

    @Transactional(readOnly = true)
    public List<Producto> getProductosPorCategoria(Integer idCategoria) {

        return productoRepository.findByCategoria_IdCategoria(idCategoria);
    }

    // Semana 8: consulta derivada por rango de precio
    @Transactional(readOnly = true)
    public List<Producto> getProductosPorPrecioDerivada(
            BigDecimal precioMin, BigDecimal precioMax) {

        return productoRepository.findByPrecioBetweenOrderByPrecioAsc(
                precioMin, precioMax);
    }

    // Semana 8: consulta JPQL por rango de precio
    @Transactional(readOnly = true)
    public List<Producto> getProductosPorPrecioJPQL(
            BigDecimal precioMin, BigDecimal precioMax) {

        return productoRepository.consultaJPQLPorPrecio(
                precioMin, precioMax);
    }

    // Semana 8: consulta SQL nativa por rango de precio
    @Transactional(readOnly = true)
    public List<Producto> getProductosPorPrecioSQL(
            BigDecimal precioMin, BigDecimal precioMax) {

        return productoRepository.consultaSQLPorPrecio(
                precioMin, precioMax);
    }

}