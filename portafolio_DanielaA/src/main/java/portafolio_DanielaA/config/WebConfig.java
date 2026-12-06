package portafolio_DanielaA.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // Imágenes de categorías
        Path carpetaCategorias = Paths.get("uploads", "categorias")
                .toAbsolutePath()
                .normalize();

        // Imágenes de productos
        Path carpetaProductos = Paths.get("uploads", "productos")
                .toAbsolutePath()
                .normalize();

        // Imágenes de usuarios
        Path carpetaUsuarios = Paths.get("uploads", "usuarios")
                .toAbsolutePath()
                .normalize();

        // Configuración de categorías
        registry.addResourceHandler("/imagenes/categorias/**")
                .addResourceLocations(carpetaCategorias.toUri().toString());

        // Configuración de productos
        registry.addResourceHandler("/imagenes/productos/**")
                .addResourceLocations(carpetaProductos.toUri().toString());

        // Configuración de usuarios
        registry.addResourceHandler("/imagenes/usuarios/**")
                .addResourceLocations(carpetaUsuarios.toUri().toString());
    }
}