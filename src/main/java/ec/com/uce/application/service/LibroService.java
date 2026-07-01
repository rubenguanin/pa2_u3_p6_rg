package ec.com.uce.application.service;

import ec.com.uce.domain.model.Autor;
import ec.com.uce.domain.model.Libro;
import ec.com.uce.infraestructure.repository.LibroRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional

public class LibroService {
    @Inject
    private LibroRepositoryImpl libroRepositoryImpl;
    @Inject
    private AutorService autorService;

    @TiempoEjecucion
    public void registrarLibro(Libro libro) {
        this.libroRepositoryImpl.persist(libro);

        Autor autor = new Autor();
        autor.setNombre("Ruben");
        autor.setNacionalidad("Quito");
        this.autorService.guardar(autor);
        this.autorService.validarAutor("Ruben");
         this.autorService.buscarPorId(1);
         this.autorService.notificarRegistro(autor);

    }

}
