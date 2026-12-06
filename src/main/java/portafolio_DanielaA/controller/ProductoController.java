/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA.controller;

/**
 *
 * @author dania
 */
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
import portafolio_DanielaA.service.FirebaseStorageService;
import org.springframework.security.core.Authentication;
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
    private final FirebaseStorageService firebaseStorageService;
    private final Path carpetaImagenes =
            Paths.get("uploads", "productos").toAbsolutePath().normalize();
    public ProductoController(
            ProductoService productoService,
            CategoriaService categoriaService, FirebaseStorageService firebaseStorageService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
        this.firebaseStorageService = firebaseStorageService;
    }
    @GetMapping("/listado")
    public String listado(Model model, Authentication authentication) {
        boolean admin = authentication != null && authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        List<Producto> productos = productoService.getProductos(!admin);
        List<Categoria> categorias = categoriaService.getCategorias(!admin);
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
            if (imagenFile != null && !imagenFile.isEmpty()) {
                String urlFirebase = firebaseStorageService.subir(imagenFile, "productos");
                if (urlFirebase != null) {
                    producto.setRutaImagen(urlFirebase);
                } else {
                Files.createDirectories(carpetaImagenes);
                String nombreOriginal = Paths
                        .get(imagenFile.getOriginalFilename())
                        .getFileName().toString();
                String extension = "";
                int punto = nombreOriginal.lastIndexOf(".");
                if (punto >= 0) {
                    extension = nombreOriginal.substring(punto);
                }
                String nombreArchivo = UUID.randomUUID() + extension;
                Path destino = carpetaImagenes.resolve(nombreArchivo);
                Files.copy(
                        imagenFile.getInputStream(),
                        destino,
                        StandardCopyOption.REPLACE_EXISTING
                );
                producto.setRutaImagen(
                        "/imagenes/productos/" + nombreArchivo
                );
                }
            } else if (producto.getIdProducto() != null) {
                Producto existente =
                        productoService.getProducto(producto.getIdProducto());
                producto.setRutaImagen(existente.getRutaImagen());
            }
            productoService.save(producto);
            redirectAttributes.addFlashAttribute(
                    "mensaje", "Producto guardado correctamente"
            );
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo guardar la imagen del producto");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo guardar el producto. Revise los datos y la categoría seleccionada.");
        }
        return "redirect:/producto/listado";
    }
    @GetMapping("/modificar/{idProducto}")
    public String modificar(
            @PathVariable Integer idProducto,
            Model model) {
        Producto producto = productoService.getProducto(idProducto);
        List<Categoria> categorias = categoriaService.getCategorias(false);
        model.addAttribute("producto", producto);
        model.addAttribute("categorias", categorias);
        return "producto/modifica";
    }
    @PostMapping("/eliminar/{idProducto}")
    public String eliminar(
            @PathVariable Integer idProducto,
            RedirectAttributes redirectAttributes) {
        try {
            productoService.delete(idProducto);
            redirectAttributes.addFlashAttribute("mensaje", "Producto eliminado correctamente");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar un producto que ya forma parte de una venta.");
        }
        return "redirect:/producto/listado";
    }
}