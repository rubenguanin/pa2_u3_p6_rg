package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
        @Inject
        private FacturaService facturaService;

        @Inject
        private MailService mailService;
        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre hilo main" + nombreHilo);

            System.out.println("Prueba nuevo Proyecto");

            Factura factura = new Factura();
            factura.setFecha(LocalDate.of(2026, 10, 1));
            factura.setNumero("001-003");
            factura.setRuc("123456789");

            this.facturaService.guardar(factura);

            /*
             * Factura fact = this.facturaService.buscarporId(1);
             * System.out.println(fact.getNumero());
             */

            /* Mail mail = new Mail();
            mail.setRemitente("ra@uce.ec");
            mail.setDestinatario("al@uce.edu.ec");
            mail.setAsunto("Prueba");
            mail.setFechaEnvio(LocalDate.of(2026, 06, 25));

            this.mailService.guardar(mail);

            Mail buscarMail = this.mailService.buscarPorId(1);
            System.out.println(buscarMail.getAsunto());

            Reporte reporte = new Reporte();
            reporte.setTitulo("Reporte codigo");
            reporte.setDescripcion("Reporte de prueba del codiugo");
            reporte.setFechaCreacion(LocalDate.of(2026, 06, 25));
            reporte.setAutor("Ruben ");

            this.reporteService.guardar(reporte);

            Reporte buscarReporte = this.reporteService.buscarPorId(1);
            System.out.println(buscarReporte.getDescripcion()); */

            return 0;
        }

    }

}
