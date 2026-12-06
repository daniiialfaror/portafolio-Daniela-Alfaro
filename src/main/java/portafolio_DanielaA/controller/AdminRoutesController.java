package portafolio_DanielaA.controller;
import org.springframework.stereotype.Controller; import org.springframework.web.bind.annotation.GetMapping; import org.springframework.web.bind.annotation.RequestMapping;
@Controller public class AdminRoutesController {@GetMapping("/usuario_rol/mantenimiento") public String usuariosRoles(){return "redirect:/usuario/listado";}@GetMapping("/ruta/listado") public String rutas(){return "redirect:/role/listado";}}
