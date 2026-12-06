package portafolio_DanielaA.service;

import jakarta.mail.MessagingException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashSet;
import java.util.Locale;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

import portafolio_DanielaA.domain.Rol;
import portafolio_DanielaA.domain.Usuario;
import portafolio_DanielaA.repository.RolRepository;

@Service
public class RegistroService {

    @Autowired
    private CorreoService correoService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RolRepository rolRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${servidor.http:http://localhost:8080}")
    private String servidor;

    // Verificar el enlace de activación
    public Model activar(Model model, String username, String clave) {

        Optional<Usuario> usuarioOpt =
                usuarioService.getUsuarioPorUsername(username);

        if (usuarioOpt.isPresent()) {

            Usuario usuario = usuarioOpt.get();

            if (!usuario.getActivo()
                    && passwordEncoder.matches(
                            clave, usuario.getPassword())) {

                model.addAttribute("usuario", usuario);

            } else {

                model.addAttribute(
                        "titulo", "Activación de cuenta");

                model.addAttribute(
                        "mensaje",
                        "El enlace de activación no es válido o ya fue utilizado.");
            }

        } else {

            model.addAttribute(
                    "titulo", "Activación de cuenta");

            model.addAttribute(
                    "mensaje",
                    "No se encontró el usuario.");
        }

        return model;
    }

    // Finalizar la activación del usuario
    public void activar(
            Usuario usuarioFormulario,
            MultipartFile imagenFile) {

        Usuario usuario = usuarioService
                .getUsuarioPorUsername(
                        usuarioFormulario.getUsername())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Usuario no encontrado."));

        if (usuario.getActivo()) {
            throw new IllegalStateException(
                    "Esta cuenta ya está activada.");
        }

        if (usuarioFormulario.getPassword() == null
                || usuarioFormulario.getPassword().isBlank()) {

            throw new IllegalArgumentException(
                    "Debe ingresar una contraseña.");
        }

        // Encriptar la contraseña definitiva
        usuario.setPassword(
                passwordEncoder.encode(
                        usuarioFormulario.getPassword()));

        usuario.setActivo(true);

        // Guardar imagen si seleccionó una
        guardarImagen(usuario, imagenFile);

        usuarioService.save(usuario);
    }

    // Crear usuario y enviar correo de activación
    public Model crearUsuario(
            Model model,
            Usuario usuario) throws MessagingException {

        model.addAttribute(
                "titulo", "Registro de usuario");

        if (usuarioService.existeUsuario(
                usuario.getUsername(),
                usuario.getCorreo())) {

            model.addAttribute(
                    "mensaje",
                    "El nombre de usuario o correo ya existe.");

            return model;
        }

        // Buscar rol predeterminado
        Optional<Rol> rolOpt = rolRepository.findAll()
                .stream()
                .filter(rol ->
                        "USER".equalsIgnoreCase(rol.getRol()))
                .findFirst();

        if (rolOpt.isEmpty()) {

            model.addAttribute(
                    "mensaje",
                    "No se encontró el rol USER en la base de datos.");

            return model;
        }

        // Generar clave temporal para el enlace
        String clave = generarClave();

        usuario.setActivo(false);

        // Guardar la clave temporal encriptada
        usuario.setPassword(
                passwordEncoder.encode(clave));

        if (usuario.getRoles() == null) {
            usuario.setRoles(new HashSet<>());
        }

        usuario.getRoles().add(rolOpt.get());

        // Guardar usuario
        usuarioService.save(usuario);

        // Enviar correo de activación
        enviarCorreoActivacion(usuario, clave);

        model.addAttribute(
                "mensaje",
                "Se ha enviado un correo de activación a "
                + usuario.getCorreo()
                + ". Revise su bandeja de entrada.");

        return model;
    }

    // Recuperar contraseña
    public Model recordarUsuario(
            Model model,
            Usuario usuarioFormulario)
            throws MessagingException {

        model.addAttribute(
                "titulo", "Recuperación de contraseña");

        String username = usuarioFormulario.getUsername();
        String correo = usuarioFormulario.getCorreo();

        Optional<Usuario> usuarioOpt =
                usuarioService.getUsuarioPorUsernameOCorreo(
                        username,
                        correo);

        if (usuarioOpt.isEmpty()) {

            model.addAttribute(
                    "mensaje",
                    "No se encontró un usuario con esos datos.");

            return model;
        }

        Usuario usuario = usuarioOpt.get();

        // Generar clave temporal
        String clave = generarClave();

        usuario.setPassword(
                passwordEncoder.encode(clave));

        usuario.setActivo(false);

        usuarioService.save(usuario);

        // Enviar correo de recuperación
        enviarCorreoRecordar(usuario, clave);

        model.addAttribute(
                "mensaje",
                "Se ha enviado un correo de recuperación a "
                + usuario.getCorreo()
                + ". Revise su bandeja de entrada.");

        return model;
    }

    // Generar clave temporal aleatoria
    private String generarClave() {

        String caracteres =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
                + "abcdefghijklmnopqrstuvwxyz"
                + "0123456789";

        StringBuilder clave = new StringBuilder();

        for (int i = 0; i < 40; i++) {

            int posicion = (int)
                    (Math.random() * caracteres.length());

            clave.append(caracteres.charAt(posicion));
        }

        return clave.toString();
    }

    // Enviar correo de activación
    private void enviarCorreoActivacion(
            Usuario usuario,
            String clave) throws MessagingException {

        String enlace = servidor
                + "/registro/activacion/"
                + usuario.getUsername()
                + "/"
                + clave;

        String contenido =
                "<h2>Activación de cuenta TechShop</h2>"
                + "<p>Hola "
                + usuario.getNombre()
                + " "
                + usuario.getApellidos()
                + ",</p>"
                + "<p>Gracias por registrarte en TechShop.</p>"
                + "<p>Para activar tu cuenta, ingresa al siguiente enlace:</p>"
                + "<p><a href='"
                + enlace
                + "'>Activar mi cuenta</a></p>"
                + "<p>Si no solicitaste este registro, puedes ignorar este correo.</p>";

        correoService.enviarCorreoHtml(
                usuario.getCorreo(),
                "Activación de cuenta TechShop",
                contenido);
    }

    // Enviar correo de recuperación
    private void enviarCorreoRecordar(
            Usuario usuario,
            String clave) throws MessagingException {

        String enlace = servidor
                + "/registro/activacion/"
                + usuario.getUsername()
                + "/"
                + clave;

        String contenido =
                "<h2>Recuperación de contraseña TechShop</h2>"
                + "<p>Hola "
                + usuario.getNombre()
                + " "
                + usuario.getApellidos()
                + ",</p>"
                + "<p>Solicitaste recuperar tu contraseña.</p>"
                + "<p>Para establecer una nueva contraseña, ingresa al siguiente enlace:</p>"
                + "<p><a href='"
                + enlace
                + "'>Recuperar contraseña</a></p>"
                + "<p>Si no solicitaste este cambio, puedes ignorar este correo.</p>";

        correoService.enviarCorreoHtml(
                usuario.getCorreo(),
                "Recuperación de contraseña TechShop",
                contenido);
    }

    // Guardar imagen del usuario
    private void guardarImagen(
            Usuario usuario,
            MultipartFile imagenFile) {

        if (imagenFile == null || imagenFile.isEmpty()) {
            return;
        }

        try {

            Path carpetaImagenes = Paths.get(
                    "uploads", "usuarios")
                    .toAbsolutePath()
                    .normalize();

            Files.createDirectories(carpetaImagenes);

            String nombreOriginal =
                    imagenFile.getOriginalFilename();

            String extension = "";

            if (nombreOriginal != null
                    && nombreOriginal.contains(".")) {

                extension = nombreOriginal.substring(
                        nombreOriginal.lastIndexOf("."));
            }

            String nombreArchivo =
                    UUID.randomUUID() + extension;

            Path rutaArchivo =
                    carpetaImagenes.resolve(nombreArchivo);

            Files.copy(
                    imagenFile.getInputStream(),
                    rutaArchivo,
                    StandardCopyOption.REPLACE_EXISTING);

            usuario.setRutaImagen(
                    "/imagenes/usuarios/" + nombreArchivo);

        } catch (IOException e) {

            throw new RuntimeException(
                    "No se pudo guardar la imagen.", e);
        }
    }
}