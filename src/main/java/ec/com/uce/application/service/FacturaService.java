package ec.com.uce.application.service;

import java.time.LocalDate;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaService {
    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;
    @Inject
    private MailService mailService;

    @TiempoEjecucion
    public void guardar(Factura factura) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre hilo Factura" + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());
        // (Paralela/Hilos)
        // Se usa cuando necesito optimizar tiempo de ejecucion (uso en entornos
        // concurrentes)
        // - Para ciertos tipos de logica
        // - Cuando dos o varias cosas no dependen el uno del otro ahi se puede ejecutar
        // en paralelo
        // - Paralelo ejecutar 2 o mas acciones al mismo tiempo
        // - Siempre se ejecutara en un hilo independiente
        this.facturaRepositoryImpl.persist(factura);

        // Sirve para el CRUD base
        // factura.persist();

        Reporte repo = new Reporte();
        repo.setAutor("autor");
        repo.setDescripcion("mio");
        repo.setFechaCreacion(LocalDate.now());
        repo.setTitulo("titulo");
        this.reporteService.guardar(repo);

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("destinatario");
        mail.setRemitente("remitente");
        mail.setFechaEnvio(LocalDate.now());
       // this.mailService.guardar(mail);

        // Si necesito una consulta JPQL usar el this
        // this.facturaRepositoryImpl.persist(factura);

    }

    public Factura buscarporId(Integer id) {
        return Factura.findById(id);

        // return this.facturaRepositoryImpl.findById(id);

    }

}
