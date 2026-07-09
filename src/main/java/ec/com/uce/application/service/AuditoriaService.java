package ec.com.uce.application.service;

import ec.com.uce.domain.model.Auditoria;
import ec.com.uce.infraestructure.repository.AuditoriaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AuditoriaService {
    @Inject
    private AuditoriaRepositoryImpl auditoriaRepository;

    public void crear(Auditoria auditoria) {
        this.auditoriaRepository.persist(auditoria);
    }

    public void actualizar(Auditoria auditoria) {
        this.auditoriaRepository.getEntityManager().merge(auditoria);
    }

    public void eliminar(Auditoria auditoria) {
        this.auditoriaRepository.delete(auditoria);
    }

}

//ahora quiero que cada vez que se guarde in estudiante se va a disparar un interceptor que se llame arihvo interceptor 
