package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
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
        private FacturaServiceParalelo facturaServiceParalelo;

        @Inject
        private FacturaServiceCompletableFuture completableFuture;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre hilo main" + nombreHilo);
            System.out.println("ID " + Thread.currentThread().threadId());

            System.out.println("Prueba nuevo Proyecto");

            Factura factura = new Factura();
            factura.setFecha(LocalDate.of(2026, 10, 1));
            factura.setNumero("001-003");
            factura.setRuc("123456789");

            this.completableFuture.guardarP(factura);

            return 0;
        }

    }

}
