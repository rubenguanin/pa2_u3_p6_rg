package ec.com.uce.application.service;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@TiempoEjecucion
@Interceptor
@Priority(1)
public class TiempoEjecucionInterceptor {
    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();

        try {   
            return context.proceed();
        } finally {
            long fin = System.currentTimeMillis();

            System.out.println(
                    "Tiempo de ejecución de "
                            + context.getMethod().getName()
                            + ": "
                            + (fin - inicio)
                            + " ms");
        }
    }
}
