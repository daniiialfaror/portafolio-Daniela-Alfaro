/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA;

/**
 *
 * @author dania
 */
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GenerarHash {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String password = "TechShop2026*";

        String hash = encoder.encode(password);

        System.out.println("Contraseña: " + password);
        System.out.println("Hash: " + hash);
    }
}
