package ec.com.uce.application.service;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    public void guardar(Factura factura) {

        // Sirve para el CRUD base
        factura.persist();

        // Si necesito una consulta JPQL usar el this
        // this.facturaRepositoryImpl.persist(factura);
    }

    public Factura buscarporId(Integer id) {
        return Factura.findById(id);

        // return this.facturaRepositoryImpl.findById(id);

    }

}
