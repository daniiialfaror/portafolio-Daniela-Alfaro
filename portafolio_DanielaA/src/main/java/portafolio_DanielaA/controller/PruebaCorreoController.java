/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA.controller;

/**
 *
 * @author dania
 */
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import portafolio_DanielaA.service.CorreoService;

@RestController
public class PruebaCorreoController {

    @Autowired
    private CorreoService correoService;

    @GetMapping("/prueba-correo")
    public String pruebaCorreo() {

        correoService.enviarCorreo(
                "daniialfaror2025@gmail.com",
                "Prueba de Gmail - TechShop",
                "Hola, este es un correo de prueba enviado desde mi proyecto Spring Boot."
        );

        return "Correo enviado correctamente";
    }
}
