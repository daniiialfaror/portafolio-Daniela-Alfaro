package portafolio_DanielaA.controller;

import portafolio_DanielaA.domain.Rol;
import portafolio_DanielaA.service.RolService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/rol")
public class RolController {

    @Autowired
    private RolService rolService;

    @GetMapping("/listado")
    public String listado(Model model) {

        var roles = rolService.getRoles();

        model.addAttribute("roles", roles);
        model.addAttribute("totalRoles", roles.size());
        model.addAttribute("rol", new Rol());

        return "rol/listado";
    }
}