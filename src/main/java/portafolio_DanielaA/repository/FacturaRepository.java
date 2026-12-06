package portafolio_DanielaA.repository;
import portafolio_DanielaA.domain.Factura; import java.util.List; import org.springframework.data.jpa.repository.JpaRepository;
public interface FacturaRepository extends JpaRepository<Factura,Integer>{ List<Factura> findByUsuario_IdUsuarioOrderByFechaDesc(Integer idUsuario); }
