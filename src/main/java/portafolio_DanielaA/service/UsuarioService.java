package portafolio_DanielaA.service;
import portafolio_DanielaA.domain.*; import portafolio_DanielaA.repository.*; import java.util.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
@Service public class UsuarioService {
 private final UsuarioRepository usuarios; private final RolRepository roles; private final PasswordEncoder encoder;
 public UsuarioService(UsuarioRepository u,RolRepository r,PasswordEncoder e){usuarios=u;roles=r;encoder=e;}
 @Transactional(readOnly=true) public List<Usuario> listar(){return usuarios.findAll();}
 @Transactional(readOnly=true) public Usuario obtener(Integer id){return usuarios.findById(id).orElseThrow(()->new IllegalArgumentException("Usuario no encontrado"));}
 @Transactional public Usuario guardar(Usuario u,String rolNombre){if(u.getIdUsuario()==null && (u.getPassword()==null||u.getPassword().isBlank())) throw new IllegalArgumentException("La contraseña es obligatoria");
  if(u.getPassword()!=null&&!u.getPassword().isBlank()&&!u.getPassword().startsWith("$2"))u.setPassword(encoder.encode(u.getPassword()));
  if(u.getRoles()==null)u.setRoles(new HashSet<>()); if(rolNombre!=null&&!rolNombre.isBlank()){Rol r=roles.findByNombreIgnoreCase(rolNombre).orElseThrow(()->new IllegalArgumentException("El rol no existe en la tabla rol"));u.getRoles().clear();u.getRoles().add(r);} return usuarios.save(u);}
 @Transactional public void eliminar(Integer id){usuarios.deleteById(id);}
}
