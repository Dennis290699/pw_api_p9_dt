package uce.edu.web.api.concesionario.application.representation;

import java.util.ArrayList;
import java.util.List;
import uce.edu.web.api.concesionario.domain.Vehiculo;

public class VehiculoRepresentation {
    public Long id;
    public String marca;
    public String modelo;
    public String chasis;
    public java.time.LocalDate fechaFabricacion;
    public java.time.LocalDate fechaMatricula;
    public List<Link> links = new ArrayList<>();

    public static VehiculoRepresentation from(Vehiculo vehiculo) {
        VehiculoRepresentation rep = new VehiculoRepresentation();
        rep.id = vehiculo.getId();
        rep.marca = vehiculo.getMarca();
        rep.modelo = vehiculo.getModelo();
        rep.chasis = vehiculo.getChasis();
        rep.fechaFabricacion = vehiculo.getFechaFabricacion();
        rep.fechaMatricula = vehiculo.getFechaMatricula();
        return rep;
    }

    public void addLink(String rel, String href) {
        this.links.add(new Link(rel, href));
    }
}
