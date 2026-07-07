package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.CompletableFuture;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacturaServiceCompletableFuture {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;
    @Inject
    private MailService mailService;

    @TiempoEjecucion
    public void guardarP(Factura factura) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre hilo Factura" + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.facturaRepositoryImpl.persist(factura);

        Reporte repo = new Reporte();
        repo.setAutor("autor");
        repo.setDescripcion("mio");
        repo.setFechaCreacion(LocalDate.now());
        repo.setTitulo("titulo");

        CompletableFuture<Void> completableReporte = CompletableFuture
                .runAsync(() -> this.reporteService.guardar(repo));

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("destinatario");
        mail.setRemitente("remitente");
        mail.setFechaEnvio(LocalDate.now());

        CompletableFuture<Void> completableMail = CompletableFuture
                .runAsync(() -> this.mailService.guardar(mail));

        CompletableFuture.allOf(completableReporte, completableMail).join();

    }

}
