package semaforos.services;

import semaforos.models.Pedido;

public class PasarelaPago {
    public boolean procesar(Pedido pedido) throws InterruptedException {
        System.out.println(pedido + " -> Procesando pago");
        // Tiempo simulado
        Thread.sleep(2000);
        System.out.println(pedido + " -> Pago aprobado ");
        return true;

    }
}
