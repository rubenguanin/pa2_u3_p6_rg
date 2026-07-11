package ec.com.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import ec.com.uce.application.service.CursoService;
import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.FacturaServiceCompletableFuture;
import ec.com.uce.application.service.FacturaServiceParalelo;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Curso;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Reporte;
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
        private FacturaServiceCompletableFuture completableFuture;

        @Inject
        private CursoService cursoService;

        @Inject
        private ReporteService reporteService;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre hilo main" + nombreHilo);
            System.out.println("ID " + Thread.currentThread().threadId());
            List<Reporte> lista = new ArrayList<>();

            System.out.println("Prueba nuevo Proyecto");
            for (int i = 0; i < 100000; i++) {
                Reporte r1 = new Reporte();
                r1.setTitulo("Mio+i");
                r1.setDescripcion("mio" + i);
                r1.setFechaCreacion(null);
                r1.setAutor("Yo" + i);
                lista.add(r1);

                 
             }
            //this.reporteService.guardarListaReportes(lista);
            this.reporteService.guardarListaReportesParalelo(lista);
            return 0;
        }

    }

}
