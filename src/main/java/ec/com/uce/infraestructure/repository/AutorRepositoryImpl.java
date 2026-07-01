package ec.com.uce.infraestructure.repository;

import ec.com.uce.domain.model.Autor;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class AutorRepositoryImpl implements PanacheRepositoryBase<Autor, Integer> {

    public Autor buscarPorNombre(String nombre) {
        return this.find("nombre", nombre).firstResult();
    }

}
