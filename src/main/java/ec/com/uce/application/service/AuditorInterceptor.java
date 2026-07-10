package ec.com.uce.application.service;

import java.time.LocalDateTime;
import java.util.Arrays;

import ec.com.uce.domain.model.Auditoria;
import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Auditor
@Interceptor

public class AuditorInterceptor {
    @Inject
    private AuditoriaService auditoriaService;

    @AroundInvoke
    public Object medirTiempoEjecucion(InvocationContext context) throws Exception {
        long inicio = System.currentTimeMillis();

        try {
            return context.proceed();

        } finally {

            long fin = System.currentTimeMillis();
            long tiempo = fin - inicio;
            String metodo = context.getMethod().getName();
            String argumentos = Arrays.toString(context.getParameters());
            if (argumentos.length() > 255) {
                argumentos = argumentos.substring(0, 255);
            }
            System.out.println("Método: " + metodo);
            System.out.println("Argumentos: " + argumentos);
            System.out.println("Tiempo: " + tiempo + " ms");

            Auditoria auditoria = new Auditoria();
            auditoria.setNombreMetodo(metodo);
            auditoria.setArgumentos(argumentos);
            auditoria.setFechaHoraEjecucion(LocalDateTime.now());
            auditoria.setTiempoEjecucionMs(tiempo);

            auditoriaService.crear(auditoria);

        }

    }

}