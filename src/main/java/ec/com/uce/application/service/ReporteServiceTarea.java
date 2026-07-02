package ec.com.uce.application.service;

import ec.com.uce.domain.model.Reporte;
import jakarta.inject.Inject;

public class ReporteServiceTarea implements Runnable {

   // @Inject
    private ReporteService reporteService;

    private Reporte reporte;

    public ReporteServiceTarea(Reporte reporte, ReporteService reporteService) {
        this.reporte = reporte;
        this.reporteService = reporteService;
    }

    @Override
    public void run() {

        System.out.println("Hilo reporte ");
        this.reporteService.guardar(reporte);

    }

}
