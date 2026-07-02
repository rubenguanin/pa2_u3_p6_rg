package ec.com.uce.application.service;

import java.time.LocalDate;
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

    @TiempoEjecucion
    public void guardarP(Factura factura) {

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
        ReporteServiceTarea reporteTarea = new ReporteServiceTarea(repo, reporteService);
        Future<?> reporteFuturo = executorService.submit(reporteTarea);
        // executorService.submit(reporteTarea);

        Mail mail = new Mail();
        mail.setAsunto("Factura");
        mail.setDestinatario("destinatario");
        mail.setRemitente("remitente");
        mail.setFechaEnvio(LocalDate.now());
        MailServiceTarea mailTarea = new MailServiceTarea(mail,mailService);
        Future<?> mailFuturo = executorService.submit(mailTarea);
        // executorService.submit(reporteTarea);

        // Cerrar el proceso de ejecucin
        //executorService.shutdown();
        try {
            reporteFuturo.get();
            mailFuturo.get();
            Thread.sleep(20000);

        } catch (Exception e) {

        }        executorService.shutdown();


    }
}
