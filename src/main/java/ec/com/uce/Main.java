package ec.com.uce;

import java.time.LocalDate;

import ec.com.uce.application.service.FacturaService;
import ec.com.uce.application.service.LibroService;
import ec.com.uce.application.service.MailService;
import ec.com.uce.application.service.ReporteService;
import ec.com.uce.domain.model.Factura;
import ec.com.uce.domain.model.Libro;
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
        private LibroService libroService;

        @Override
        public int run(String... args) throws Exception {

            String nombreHilo = Thread.currentThread().getName();
            System.out.println("nombre hilo main" + nombreHilo);

            System.out.println("Prueba nuevo Proyecto");

            Libro libro = new Libro();
            libro.setTitulo("Mi primer Libro");
            libro.setEditorial("Universidad Central");
            libro.setPrecio(100.0);

            this.libroService.registrarLibro(libro);

            return 0;
        }

    }

}
