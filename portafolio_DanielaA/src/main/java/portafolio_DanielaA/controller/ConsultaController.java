package portafolio_DanielaA.controller;

import java.math.BigDecimal;

import portafolio_DanielaA.repository.CategoriaRepository;
import portafolio_DanielaA.repository.ProductoRepository;
import portafolio_DanielaA.service.ProductoService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ConsultaController {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;
    private final ProductoService productoService;

    public ConsultaController(
            CategoriaRepository categoriaRepository,
            ProductoRepository productoRepository,
            ProductoService productoService) {

        this.categoriaRepository = categoriaRepository;
        this.productoRepository = productoRepository;
        this.productoService = productoService;
    }

    // Consulta existente por categoría
    @GetMapping("/consultas/listado")
    public String listado(
            @RequestParam(required = false) Integer idCategoria,
            Model model) {

        model.addAttribute("categorias", categoriaRepository.findAll());

        if (idCategoria != null) {
            model.addAttribute("productos",
                    productoRepository.findByCategoria_IdCategoria(idCategoria));

            model.addAttribute("idCategoria", idCategoria);
        }

        return "consultas/listado";
    }

    // Consulta de productos por rango de precio
    @GetMapping("/consultas/precio")
    public String consultaPrecio(
            @RequestParam(required = false) BigDecimal precioMin,
            @RequestParam(required = false) BigDecimal precioMax,
            @RequestParam(defaultValue = "DERIVADA") String tipoConsulta,
            Model model) {

        model.addAttribute("precioMin", precioMin);
        model.addAttribute("precioMax", precioMax);
        model.addAttribute("tipoConsulta", tipoConsulta);

        if (precioMin != null
                && precioMax != null
                && precioMin.compareTo(precioMax) <= 0) {

            switch (tipoConsulta) {

                case "JPQL":
                    model.addAttribute("productos",
                            productoService.getProductosPorPrecioJPQL(
                                    precioMin, precioMax));
                    break;

                case "SQL":
                    model.addAttribute("productos",
                            productoService.getProductosPorPrecioSQL(
                                    precioMin, precioMax));
                    break;

                default:
                    model.addAttribute("productos",
                            productoService.getProductosPorPrecioDerivada(
                                    precioMin, precioMax));
                    tipoConsulta = "DERIVADA";
                    model.addAttribute("tipoConsulta", tipoConsulta);
                    break;
            }

            model.addAttribute("busquedaRealizada", true);

        } else {
            model.addAttribute("busquedaRealizada", false);
        }

        return "consultas/precio";
    }
}