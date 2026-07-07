package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
@Dependent

public class ReporteServiceTarea implements Runnable {

    @Inject
    private ReporteService reporteService;

    private Reporte reporte;

     

    

    public ReporteService getReporteService() {
        return reporteService;
    }



    public void setReporteService(ReporteService reporteService) {
        this.reporteService = reporteService;
    }



    public Reporte getReporte() {
        return reporte;
    }



    public void setReporte(Reporte reporte) {
        this.reporte = reporte;
    }



    @Override
    public void run() {

        System.out.println("Hilo reporte ");
        this.reporteService.guardar(reporte);

    }

}
