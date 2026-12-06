/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA.controller;

/**
 *
 * @author dania
 */
import java.util.Collections;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import portafolio_DanielaA.service.CategoriaService;
import portafolio_DanielaA.service.ProductoService;

@Controller
public class IndexController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private ProductoService productoService;

    @GetMapping("/")
    public String inicio(
            @RequestParam(value = "idCategoria", required = false)
            Integer idCategoria,
            Model model) {

        var categorias = categoriaService.getCategorias(false);

        // Si no se seleccionó una categoría,
        // se utiliza la primera disponible
        if (idCategoria == null && !categorias.isEmpty()) {
            idCategoria = categorias.get(0).getIdCategoria();
        }

        // Enviar categorías a la vista
        model.addAttribute("categorias", categorias);

        // Enviar categoría seleccionada
        model.addAttribute("idCategoria", idCategoria);

        // Obtener productos de la categoría seleccionada
        if (idCategoria != null) {

            var productos = productoService
                    .getProductosPorCategoria(idCategoria);

            model.addAttribute("productos", productos);

        } else {

            model.addAttribute("productos", Collections.emptyList());

        }

        return "index";
    }
}