
package portafolio_DanielaA.controller;

import portafolio_DanielaA.domain.Usuario;
import portafolio_DanielaA.service.RegistroService;

import jakarta.mail.MessagingException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/registro")
public class RegistroController {

    @Autowired
    private RegistroService registroService;

    // Mostrar formulario de registro
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro/nuevo";
    }

    // Mostrar formulario de recuperación
    @GetMapping("/recordar")
    public String recordar(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "registro/recordar";
    }

    // Crear usuario
    @PostMapping("/crearUsuario")
    public String crearUsuario(
            Model model,
            Usuario usuario) throws MessagingException {

        registroService.crearUsuario(model, usuario);

        return "registro/salida";
    }

    // Validar enlace de activación
    @GetMapping("/activacion/{usuario}/{id}")
    public String activar(
            Model model,
            @PathVariable("usuario") String username,
            @PathVariable("id") String clave) {

        registroService.activar(model, username, clave);

        if (model.containsAttribute("usuario")) {
            return "registro/activa";
        }

        return "registro/salida";
    }

    // Activar cuenta y establecer contraseña
    @PostMapping("/activar")
    public String activar(
            Usuario usuario,
            @RequestParam(
                    value = "imagenFile",
                    required = false)
            MultipartFile imagenFile) {

        registroService.activar(usuario, imagenFile);

        return "redirect:/";
    }

    // Enviar correo para recuperar contraseña
    @PostMapping("/recordarUsuario")
    public String recordarUsuario(
            Model model,
            Usuario usuario) throws MessagingException {

        registroService.recordarUsuario(model, usuario);

        return "registro/salida";
    }
}