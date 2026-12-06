package portafolio_DanielaA.repository;
import portafolio_DanielaA.domain.Rol; import java.util.Optional; import org.springframework.data.jpa.repository.JpaRepository;
public interface RolRepository extends JpaRepository<Rol,Integer>{ Optional<Rol> findByNombreIgnoreCase(String nombre); }
