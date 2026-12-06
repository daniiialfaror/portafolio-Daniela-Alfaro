package portafolio_DanielaA.config;

import portafolio_DanielaA.domain.Ruta;
import portafolio_DanielaA.repository.UsuarioRepository;
import portafolio_DanielaA.service.RutaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private RutaService rutaService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public static final String[] PUBLIC_URLS = {
        "/", "/index", "/login",
        "/css/**", "/js/**",
        "/imagenes/**", "/webjars/**",
        "/acceso_denegado"
    };

    public static final String[] USUARIO_URLS = {
        "/carrito/**"
    };

    public static final String[] ADMIN_OR_VENDEDOR_URLS = {
        "/consultas/**",
        "/producto/listado"
    };

    public static final String[] ADMIN_URLS = {
        "/administracion/**",
        "/usuario/**",
        "/role/**",
        "/usuario_rol/**",
        "/ruta/**",
        "/constante/**"
    };

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        var rutas = rutaService.getRutas();

        http.authorizeHttpRequests(auth -> {

            for (Ruta ruta : rutas) {

                if (Boolean.TRUE.equals(ruta.getRequiereRol())) {

                    auth.requestMatchers(ruta.getRuta())
                            .hasRole(ruta.getRol().getRol());

                } else {

                    auth.requestMatchers(ruta.getRuta())
                            .permitAll();
                }
            }

            auth.anyRequest().authenticated();
        })
        .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .usernameParameter("username")
                .passwordParameter("password")

                .successHandler((request, response, authentication) -> {

                    var usuario = usuarioRepository
                            .findByUsername(authentication.getName())
                            .orElse(null);

                    if (usuario != null && usuario.getRutaImagen() != null) {

                        request.getSession().setAttribute(
                                "imagenUsuario",
                                usuario.getRutaImagen()
                        );

                    }

                    response.sendRedirect("/");
                })

                .failureUrl("/login?error")
                .permitAll()
        )
        .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        )
        .exceptionHandling(exception -> exception
                .accessDeniedPage("/acceso_denegado")
        )
        .sessionManagement(session -> session
                .maximumSessions(1)
                .maxSessionsPreventsLogin(true)
        );

        return http.build();
    }
}