package ec.com.uce;

import ec.com.uce.application.service.FacturaService;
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

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Prueba nuevo Proyecto");

            /* Factura factura = new Factura();
            factura.setFecha(LocalDate.of(2026, 10, 1));
            factura.setNumero("001-003");
            factura.setRuc("123456789");

            this.facturaService.guardar(factura); */

           Factura fact = this.facturaService.buscarporId(1);
           System.out.println(fact.getNumero());

            return 0;
        }

    }

}
