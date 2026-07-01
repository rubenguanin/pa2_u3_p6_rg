package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Factura;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaRepositoryImpl implements PanacheRepositoryBase<Factura, Integer> {

public Factura buscarPorNombre(String nombre){
    return this.find("nombre", nombre).firstResult();
}

}
