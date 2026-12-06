package portafolio_DanielaA.repository;

import portafolio_DanielaA.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    public Optional<Usuario> findByUsernameAndActivoTrue(String username);

    public List<Usuario> findByActivoTrue();

    public Optional<Usuario> findByUsername(String username);

    public Optional<Usuario> findByUsernameAndPassword(
            String username, String password);

    public Optional<Usuario> findByUsernameOrCorreo(
            String username, String correo);

    public boolean existsByUsernameOrCorreo(
            String username, String correo);
}