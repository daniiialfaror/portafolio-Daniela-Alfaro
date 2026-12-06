package portafolio_DanielaA.controller;

import portafolio_DanielaA.domain.Producto;
import portafolio_DanielaA.domain.Categoria;
import portafolio_DanielaA.service.ProductoService;
import portafolio_DanielaA.service.CategoriaService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/producto")
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    private final Path carpetaImagenes =
            Paths.get("uploads", "productos")
                    .toAbsolutePath()
                    .normalize();

    public ProductoController(
            ProductoService productoService,
            CategoriaService categoriaService) {

        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {

        List<Producto> productos =
                productoService.getProductos(false);

        List<Categoria> categorias =
                categoriaService.getCategorias(false);

        model.addAttribute("productos", productos);
        model.addAttribute("totalProductos", productos.size());
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categorias);

        return "producto/listado";
    }

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute Producto producto,
            @RequestParam(value = "imagenFile", required = false)
            MultipartFile imagenFile,
            RedirectAttributes redirectAttributes) {

        try {

            // Obtener el ID de la categoría seleccionada
            Integer idCategoria = null;

            if (producto.getCategoria() != null) {
                idCategoria =
                        producto.getCategoria().getIdCategoria();
            }

            // Validar que se haya seleccionado una categoría
            if (idCategoria == null) {

                redirectAttributes.addFlashAttribute(
                        "mensaje",
                        "Debe seleccionar una categoría"
                );

                return "redirect:/producto/listado";
            }

            // Buscar la categoría correspondiente
            Categoria categoria =
                    categoriaService.getCategoria(idCategoria);

            // Asignar la categoría al producto
            producto.setCategoria(categoria);

            // Guardar imagen si se seleccionó una
            if (imagenFile != null && !imagenFile.isEmpty()) {

                Files.createDirectories(carpetaImagenes);

                String nombreOriginal = Paths
                        .get(imagenFile.getOriginalFilename())
                        .getFileName()
                        .toString();

                String extension = "";

                int punto = nombreOriginal.lastIndexOf(".");

                if (punto >= 0) {
                    extension = nombreOriginal.substring(punto);
                }

                String nombreArchivo =
                        UUID.randomUUID() + extension;

                Path destino =
                        carpetaImagenes.resolve(nombreArchivo);

                Files.copy(
                        imagenFile.getInputStream(),
                        destino,
                        StandardCopyOption.REPLACE_EXISTING
                );

                producto.setRutaImagen(
                        "/imagenes/productos/" + nombreArchivo
                );

            } else if (producto.getIdProducto() != null) {

                // Conservar la imagen al modificar
                Producto existente =
                        productoService.getProducto(
                                producto.getIdProducto()
                        );

                producto.setRutaImagen(
                        existente.getRutaImagen()
                );
            }

            // Guardar producto
            productoService.save(producto);

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Producto guardado correctamente"
            );

        } catch (IOException e) {

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "No se pudo guardar la imagen del producto"
            );
        }

        return "redirect:/producto/listado";
    }

    @GetMapping("/modificar/{idProducto}")
    public String modificar(
            @PathVariable Integer idProducto,
            Model model) {

        Producto producto =
                productoService.getProducto(idProducto);

        List<Categoria> categorias =
                categoriaService.getCategorias(false);

        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categorias);

        return "producto/modifica";
    }

    @GetMapping("/eliminar/{idProducto}")
    public String eliminar(
            @PathVariable Integer idProducto,
            RedirectAttributes redirectAttributes) {

        productoService.delete(idProducto);

        redirectAttributes.addFlashAttribute(
                "mensaje",
                "Producto eliminado correctamente"
        );

        return "redirect:/producto/listado";
    }
}