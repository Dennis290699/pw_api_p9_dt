package uce.edu.web.api.concesionario.infrastructure;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import uce.edu.web.api.concesionario.domain.Vehiculo;

@ApplicationScoped
public class VehiculoRepository implements PanacheRepository<Vehiculo> {

    public Vehiculo findByChasis(String chasis) {
        return find("chasis", chasis).firstResult();
    }
}
