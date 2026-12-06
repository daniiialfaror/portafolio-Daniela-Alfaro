package portafolio_DanielaA.controller;
import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.*;
@Controller public class LoginController {@GetMapping("/login") public String login(){return "login";} @GetMapping("/acceso-denegado") public String denied(){return "acceso-denegado";}}
