package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Curso;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.CursoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CursoService {
    @Inject
    private CursoRepositoryImpl cursoRepositoryImpl;

    public void guardar(Curso curso) {
        this.cursoRepositoryImpl.persist(curso);
    }

    @Auditor

    public void guardarLsitaCurso(List<Curso> lista) {
        for (Curso o : lista) {
            this.guardar(o);
        }

    }

    @Auditor
    public void guardarListaCursoParalelo(List<Curso> lista) {
        lista.parallelStream().forEach(cur -> {
            this.guardar(cur);

        });
    }
}
