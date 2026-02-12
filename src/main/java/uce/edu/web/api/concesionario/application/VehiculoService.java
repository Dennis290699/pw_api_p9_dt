package uce.edu.web.api.concesionario.application;

import java.util.List;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.web.api.concesionario.domain.Vehiculo;
import uce.edu.web.api.concesionario.infrastructure.VehiculoRepository;

@ApplicationScoped
public class VehiculoService {

    @Inject
    VehiculoRepository vehiculoRepository;

    public List<Vehiculo> listarTodos() {
        return vehiculoRepository.listAll();
    }

    public Vehiculo buscarPorChasis(String chasis) {
        return vehiculoRepository.findByChasis(chasis);
    }

    @Transactional
    public void crear(Vehiculo vehiculo) {
        vehiculoRepository.persist(vehiculo);
    }

    @Transactional
    public void eliminar(String chasis) {
        vehiculoRepository.delete("chasis", chasis);
    }
}
