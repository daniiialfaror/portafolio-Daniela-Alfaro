package portafolio_DanielaA.repository;
import portafolio_DanielaA.domain.Usuario; import java.util.Optional; import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario,Integer>{ Optional<Usuario> findByUsername(String username); Optional<Usuario> findByCorreo(String correo); }
