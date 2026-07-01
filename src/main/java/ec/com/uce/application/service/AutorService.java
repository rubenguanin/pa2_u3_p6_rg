package ec.com.uce.application.service;

import ec.com.uce.domain.model.Autor;
import ec.com.uce.infraestructure.repository.AutorRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class AutorService {

    @Inject
    private AutorRepositoryImpl autorRepositoryImpl;

    @TiempoEjecucion
    public void guardar(Autor autor) {
        this.autorRepositoryImpl.persist(autor);
    }

    @TiempoEjecucion
    public void validarAutor(String nombre) {
        Autor autor = this.autorRepositoryImpl.buscarPorNombre(nombre);
        if (autor != null) {
            System.out.println("Autor existe");
        } else {
            System.out.println("Autor no existe");
        }

    }

    @TiempoEjecucion
    public void buscarPorId(Integer id) {
        Autor autor = this.autorRepositoryImpl.findById(id);

    }

    @TiempoEjecucion
    public void notificarRegistro(Autor Autor) {
        System.out.println("Autor registrado correctamenete");

    }

}
