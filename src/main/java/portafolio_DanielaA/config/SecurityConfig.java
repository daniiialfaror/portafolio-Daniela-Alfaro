package portafolio_DanielaA.config;

import portafolio_DanielaA.repository.UsuarioRepository;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.stream.Collectors;

@Configuration
public class SecurityConfig {

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService userDetailsService(UsuarioRepository repo) {
        return username -> {
            var u = repo.findByUsername(username)
                    .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

            if (Boolean.FALSE.equals(u.getActivo())) {
                throw new UsernameNotFoundException("Usuario inactivo");
            }

            var authorities = u.getRoles().stream()
                    .map(r -> new SimpleGrantedAuthority(
                            "ROLE_" + r.getNombre().trim().toUpperCase().replace("ROLE_", "")
                    ))
                    .collect(Collectors.toSet());

            return User.withUsername(u.getUsername())
                    .password(u.getPassword())
                    .authorities(authorities)
                    .build();
        };
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        return http.authorizeHttpRequests(a -> a

                // Rutas públicas
                .requestMatchers(
                        "/",
                        "/login",
                        "/registro",
                        "/registro/**",
                        "/css/**",
                        "/js/**",
                        "/img/**",
                        "/imagenes/**",
                        "/webjars/**",
                        "/favicon.ico",
                        "/producto/listado",
                        "/categoria/listado",
                        "/producto/detalle/**"
                ).permitAll()

                // Solo administradores
                .requestMatchers(
                        "/usuario/**",
                        "/role/**",
                        "/constante/**",
                        "/ruta/**",
                        "/usuario_rol/**"
                ).hasRole("ADMIN")

                // Administradores y vendedores
                .requestMatchers("/consultas/**")
                .hasAnyRole("ADMIN", "VENDEDOR")

                // Administradores, vendedores y usuarios
                .requestMatchers(
                        "/carrito/**",
                        "/factura/**"
                ).hasAnyRole("ADMIN", "VENDEDOR", "USUARIO")

                // Acciones administrativas de productos y categorías
                .requestMatchers(
                        "/producto/guardar",
                        "/producto/modificar/**",
                        "/producto/eliminar/**",
                        "/categoria/guardar",
                        "/categoria/modificar/**",
                        "/categoria/eliminar/**"
                ).hasRole("ADMIN")

                // Todo lo demás requiere iniciar sesión
                .anyRequest().authenticated()

        )
        .formLogin(f -> f
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
        )
        .logout(l -> l
                .logoutSuccessUrl("/login?logout")
                .permitAll()
        )
        .exceptionHandling(e -> e
                .accessDeniedPage("/acceso-denegado")
        )
        .build();
    }
}