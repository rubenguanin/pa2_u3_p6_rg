package ec.com.uce.application.service;

import java.time.LocalDate;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Mail;
import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.FacturaRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacturaServiceParalelo {

    @Inject
    private FacturaRepositoryImpl facturaRepositoryImpl;

    @Inject
    private ReporteService reporteService;

    @Inject
    private MailService mailService;

    @Inject
    private MailServiceTarea mailServiceTarea;
    @Inject
    private ReporteServiceTarea reporteServiceTarea;

    @TiempoEjecucion
    public void guardarP(Factura factura) throws InterruptedException, ExecutionException {

        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre hilo Factura" + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

        this.facturaRepositoryImpl.persist(factura);

        // Para creacoin del Hilo, se pone el numero de hilos
        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Reporte repo = new Reporte();
        repo.setAutor("autor");
        repo.setDescripcion("mio");
        repo.setFechaCreacion(LocalDate.now());
        repo.setTitulo("titulo");

        this.reporteServiceTarea.setReporte(repo);
        //ReporteServiceTarea reporteTarea = new ReporteServiceTarea(reporteServiceTarea);

        // Future cuando se espera una respuesta
        Future<?> reporteFuturo = executorService.submit(reporteServiceTarea);

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("destinatario");
        mail.setRemitente("remitente");
        mail.setFechaEnvio(LocalDate.now());
        this.mailServiceTarea.setMail(mail);
        // MailServiceTarea mailTarea = new MailServiceTarea(mail, mailService);
        Future<?> mailFuturo = executorService.submit(mailServiceTarea);

        // siempre usando el future usar el .get para esperara esa respuesta
        reporteFuturo.get();
        mailFuturo.get();

        // Cerrar el proceso de ejecucion
        executorService.shutdown();

    }
}
