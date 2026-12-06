/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA.controller;

/**
 *
 * @author dania
 */
import portafolio_DanielaA.domain.Usuario;
import portafolio_DanielaA.service.UsuarioService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/listado")
    public String listado(Model model) {

        var usuarios = usuarioService.getUsuarios();

        model.addAttribute("usuarios", usuarios);
        model.addAttribute("totalUsuarios", usuarios.size());
        model.addAttribute("usuario", new Usuario());

        return "usuario/listado";
    }

    @GetMapping("/modificar/{idUsuario}")
    public String modificar(
            @PathVariable("idUsuario") Integer idUsuario,
            Model model) {

        var usuario = usuarioService.getUsuario(idUsuario);

        if (usuario.isPresent()) {
            model.addAttribute("usuario", usuario.get());
            return "usuario/modifica";
        }

        return "redirect:/usuario/listado";
    }

    @PostMapping("/guardar")
    public String guardar(
            Usuario usuario,
            @RequestParam(value = "imagenFile", required = false)
            MultipartFile imagenFile,
            RedirectAttributes redirectAttributes) {

        try {

            // Si es una modificación, conservar los datos existentes
            if (usuario.getIdUsuario() != null) {

                var usuarioExistente = usuarioService.getUsuario(
                        usuario.getIdUsuario());

                if (usuarioExistente.isPresent()) {

                    Usuario existente = usuarioExistente.get();

                    // Conservar imagen si no se seleccionó otra
                    usuario.setRutaImagen(existente.getRutaImagen());

                    // Conservar roles existentes
                    usuario.setRoles(existente.getRoles());

                    // Si la contraseña viene vacía, conservar la anterior
                    if (usuario.getPassword() == null
                            || usuario.getPassword().isBlank()) {

                        usuario.setPassword(existente.getPassword());

                    } else {
                        usuario.setPassword(
                                passwordEncoder.encode(usuario.getPassword()));
                    }
                }

            } else {

                // Encriptar contraseña para un usuario nuevo
                if (usuario.getPassword() != null
                        && !usuario.getPassword().isBlank()) {

                    usuario.setPassword(
                            passwordEncoder.encode(usuario.getPassword()));
                }
            }

            // Guardar imagen si se seleccionó una
            if (imagenFile != null && !imagenFile.isEmpty()) {

                Path carpetaImagenes = Paths.get(
                        "uploads", "usuarios")
                        .toAbsolutePath()
                        .normalize();

                Files.createDirectories(carpetaImagenes);

                String nombreOriginal = imagenFile.getOriginalFilename();

                String extension = "";

                if (nombreOriginal != null
                        && nombreOriginal.contains(".")) {

                    extension = nombreOriginal.substring(
                            nombreOriginal.lastIndexOf("."));
                }

                String nombreArchivo = UUID.randomUUID()
                        + extension;

                Path rutaArchivo = carpetaImagenes.resolve(
                        nombreArchivo);

                Files.copy(
                        imagenFile.getInputStream(),
                        rutaArchivo,
                        StandardCopyOption.REPLACE_EXISTING);

                usuario.setRutaImagen(
                        "/imagenes/usuarios/" + nombreArchivo);
            }

            usuarioService.save(usuario);

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Usuario guardado correctamente");

        } catch (IOException e) {

            redirectAttributes.addFlashAttribute(
                    "error",
                    "No se pudo guardar la imagen del usuario");
        }

        return "redirect:/usuario/listado";
    }

    @PostMapping("/eliminar")
    public String eliminar(
            @RequestParam("idUsuario") Integer idUsuario,
            RedirectAttributes redirectAttributes) {

        var usuario = usuarioService.getUsuario(idUsuario);

        if (usuario.isPresent()) {

            usuarioService.delete(usuario.get());

            redirectAttributes.addFlashAttribute(
                    "mensaje",
                    "Usuario eliminado correctamente");
        }

        return "redirect:/usuario/listado";
    }
}