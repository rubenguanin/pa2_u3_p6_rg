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
        private CursoService cursoService;

        @Override
        public int run(String... args) throws Exception {

            List<Curso> listaCurso=new ArrayList<>();
            for (int i =0; i<500000;i++){
                Curso c1= new Curso();
                c1.setNombre("Prog" +i);
                c1.setCreditos(2);
                c1.setDocente("No se");
                c1.setJornada("Tarde");
                c1.setModalidad("Presencial");
                listaCurso.add(c1);
            }

            cursoService.guardarLsitaCurso(listaCurso);
            //cursoService.guardarListaCursoParalelo(listaCurso);

            return 0;
        }

    }

}
