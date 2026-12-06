/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package portafolio_DanielaA.config;

/**
 *
 * @author dania
 */
import java.nio.file.Path;
import java.nio.file.Paths;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        Path carpetaCategorias = Paths.get("uploads", "categorias")
                .toAbsolutePath()
                .normalize();

        Path carpetaProductos = Paths.get("uploads", "productos")
                .toAbsolutePath()
                .normalize();

        registry.addResourceHandler("/imagenes/categorias/**")
                .addResourceLocations(carpetaCategorias.toUri().toString());

        registry.addResourceHandler("/imagenes/productos/**")
                .addResourceLocations(carpetaProductos.toUri().toString());
    }
}