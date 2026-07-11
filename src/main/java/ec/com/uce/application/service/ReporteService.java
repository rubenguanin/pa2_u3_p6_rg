package ec.com.uce.application.service;

import java.util.List;

import ec.com.uce.domain.model.Reporte;
import ec.com.uce.infraestructure.repository.ReporteRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ReporteService {
    @Inject
    private ReporteRepositoryImpl reporteRepositoryImpl;

    // @TiempoEjecucion
    public void guardar(Reporte reporte) {
        String nombreHilo = Thread.currentThread().getName();
        System.out.println("nombre hilo Reportse Service" + nombreHilo);
        System.out.println("ID:" + Thread.currentThread().threadId());

       /*  try {
            Thread.sleep(2000);

        } catch (Exception e) {
        }
 */
        this.reporteRepositoryImpl.persist(reporte);
    }

    @Auditor
    public void guardarListaReportes(List<Reporte> lista) {
        for (Reporte p : lista) {
            this.guardar(p);

        }

    }

    @Auditor
    public void guardarListaReportesParalelo(List<Reporte> lista) {
        lista.parallelStream().forEach(rep -> {
            // Aqui programo toda la logica qye quieor que se aplique a cada item
            this.guardar(rep);
        });

    }

    public Reporte buscarPorId(Integer id) {
        return this.reporteRepositoryImpl.findById(id);
    }
}
