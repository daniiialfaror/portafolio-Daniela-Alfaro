package portafolio_DanielaA.service;

import portafolio_DanielaA.domain.Rol;
import portafolio_DanielaA.repository.RolRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RolService {

    @Autowired
    private RolRepository rolRepository;

    public List<Rol> getRoles() {
        return rolRepository.findAll();
    }

    public Rol getRol(Integer idRol) {
        return rolRepository.findById(idRol).orElse(null);
    }

    public void save(Rol rol) {
        rolRepository.save(rol);
    }

    public void delete(Rol rol) {
        rolRepository.delete(rol);
    }
}