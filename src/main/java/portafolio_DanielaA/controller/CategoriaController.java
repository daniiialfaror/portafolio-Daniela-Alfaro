package portafolio_DanielaA.controller;

import portafolio_DanielaA.domain.Categoria;
import portafolio_DanielaA.service.CategoriaService;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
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
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final FirebaseStorageService firebaseStorageService;

    private final Path carpetaImagenes =
            Paths.get("uploads", "categorias").toAbsolutePath().normalize();

    public CategoriaController(CategoriaService categoriaService, FirebaseStorageService firebaseStorageService) {
        this.categoriaService = categoriaService;
        this.firebaseStorageService = firebaseStorageService;
    }

    @GetMapping("/listado")
    public String inicio(Model model, Authentication authentication) {
        boolean admin = authentication != null && authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        var categorias = categoriaService.getCategorias(!admin);
        model.addAttribute("categorias", categorias);
        model.addAttribute("totalCategorias", categorias.size());
        model.addAttribute("categoria", new Categoria());
        return "categoria/listado";
    }

    @PostMapping("/guardar")
    public String guardar(
            @ModelAttribute Categoria categoria,
            @RequestParam(value = "imagenFile", required = false)
            MultipartFile imagenFile,
            RedirectAttributes redirectAttributes) {

        try {
            if (imagenFile != null && !imagenFile.isEmpty()) {
                String urlFirebase = firebaseStorageService.subir(imagenFile, "categorias");
                if (urlFirebase != null) {
                    categoria.setRutaImagen(urlFirebase);
                } else {
                Files.createDirectories(carpetaImagenes);

                String nombreOriginal = Paths.get(
                        imagenFile.getOriginalFilename())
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
                        StandardCopyOption.REPLACE_EXISTING);

                categoria.setRutaImagen(
                        "/imagenes/categorias/" + nombreArchivo);
                }
            } else if (categoria.getIdCategoria() != null) {
                Categoria existente = categoriaService.getCategoria(
                        categoria.getIdCategoria());
                categoria.setRutaImagen(existente.getRutaImagen());
            }

            categoriaService.save(categoria);
            redirectAttributes.addFlashAttribute(
                    "mensaje", "Categoría guardada correctamente");

        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo guardar la imagen");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "No se pudo guardar la categoría. Revise que la descripción no esté repetida.");
        }

        return "redirect:/categoria/listado";
    }

    @GetMapping("/modificar/{idCategoria}")
    public String modificar(
            @PathVariable Integer idCategoria, Model model) {
        Categoria categoria = categoriaService.getCategoria(idCategoria);
        model.addAttribute("categoria", categoria);
        return "categoria/modifica";
    }

    @PostMapping("/eliminar/{idCategoria}")
    public String eliminar(
            @PathVariable Integer idCategoria,
            RedirectAttributes redirectAttributes) {
        try {
            categoriaService.delete(idCategoria);
            redirectAttributes.addFlashAttribute("mensaje", "Categoría eliminada correctamente");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", "No se puede eliminar una categoría que contiene productos.");
        }
        return "redirect:/categoria/listado";
    }
}