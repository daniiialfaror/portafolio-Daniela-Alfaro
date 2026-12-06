
package portafolio_DanielaA.service;

import portafolio_DanielaA.domain.Usuario;
import portafolio_DanielaA.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> getUsuarios() {
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> getUsuario(Integer idUsuario) {
        return usuarioRepository.findById(idUsuario);
    }

    public Optional<Usuario> getUsuarioPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }

    public Optional<Usuario> getUsuarioPorUsernameYActivo(String username) {
        return usuarioRepository.findByUsernameAndActivoTrue(username);
    }

    public Optional<Usuario> getUsuarioPorUsernameOCorreo(
            String username, String correo) {
        return usuarioRepository.findByUsernameOrCorreo(username, correo);
    }

    public Optional<Usuario> getUsuarioPorUsernameYPassword(
            String username, String password) {
        return usuarioRepository.findByUsernameAndPassword(
                username, password);
    }

    public boolean existeUsuario(String username, String correo) {
        return usuarioRepository.existsByUsernameOrCorreo(username, correo);
    }

    public Usuario save(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public void delete(Usuario usuario) {
        usuarioRepository.delete(usuario);
    }
}