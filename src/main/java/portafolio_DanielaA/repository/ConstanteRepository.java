package portafolio_DanielaA.repository;
import portafolio_DanielaA.domain.Constante; import java.util.Optional; import org.springframework.data.jpa.repository.JpaRepository;
public interface ConstanteRepository extends JpaRepository<Constante,Integer>{ Optional<Constante> findByAtributo(String atributo); }
