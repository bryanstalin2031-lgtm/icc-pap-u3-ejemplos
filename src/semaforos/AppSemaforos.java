package semaforos;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import semaforos.models.Pedido;
import semaforos.services.PasarelaPago;
import semaforos.services.PasarelaPagoLimitada;

public class AppSemaforos {
    /**
     * Garantizar el acceso unico para que un hilo pueda usar una
     * seccion critica en un momento determinado
     * 
     * -Limitando la cantidad de hilos que puedan acceder a la SC
     * - Coordinar varios hilos para que comiencen de manera simultanea
     * - Actualizar componentes mediante operaciones atomicas
     * - Combinar varios mecanismos de sincronizacion
     * 
     * @param args
     * @throws Exception
     */
    public static void main(String[] args) throws Exception {
        Pedido[] pedidos = new Pedido[] {
                new Pedido(1, "Ana", 120.00),
                new Pedido(2, "Carlos ", 85.50),
                new Pedido(3, "Maria", 210.00),
                new Pedido(4, "Pedro", 45.00),
        };
        //runEjemplo1(pedidos);
        //runEjemplo2(pedidos);
        runEjemplo3(pedidos);
    }

    /**
     * Incorporar un proceso de cierre por lote. Antes de enviar un lote de
     * pedidos a procesamiento bancario, todos deben haber completado
     * una pre etapa de validacion
     * 
     * @param pedidos
     */
    private static void runEjemplo3(Pedido[] pedidos) throws InterruptedException {
        System.out.println("\n\nEjemp[lo 3 - Con ciclos de barrera");
        PasarelaPago pasarela = new PasarelaPago();

        CyclicBarrier barrier = new CyclicBarrier(pedidos.length);
        Thread[] hilos = new Thread[pedidos.length];
        for (int i = 0; i < pedidos.length; i++) {
            Pedido p = pedidos[i];

            hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
                try {
                    // FASE 1: valida cada pedido
                    p.validar();

                    System.out.println(p + " -> esperando lote");
                    // Esperar hasta que todos esten validos

                    barrier.await(1, TimeUnit.SECONDS);

                    // FASE 2: procesar pago
                    pasarela.procesar(p);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } catch (BrokenBarrierException | TimeoutException et) {
                    System.out.println(p + " -> Lote cancelado");
                }
            });
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("\nE3- Finalizado");

    }

    private static void runEjemplo2(Pedido[] pedidos) throws InterruptedException {
        System.out.println("Ejemplo 2 - Con restricciones");
        PasarelaPagoLimitada pasarela = new PasarelaPagoLimitada(2);
        Thread[] hilos = new Thread[pedidos.length];
        for (int i = 0; i < pedidos.length; i++) {
            Pedido p = pedidos[i];

            hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
                try {
                    pasarela.procesar(p);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E2- Finalizado");
    }

    /**
     * Un negocio recibe 4 pedidos simultaneamente.
     * Todos intentan usar la misma pasarela de pagos
     * Aunque el negocio tiene controlado la pasarela solo para
     * 2 ventas concurrentes
     */
    private static void runEjemplo1(Pedido[] pedidos) throws InterruptedException {
        System.out.println("Ejemplo 1 - Sin restricciones ");

        // Unica Pasarela de pago
        PasarelaPago pago = new PasarelaPago();
        Thread[] hilos = new Thread[pedidos.length];
        for (int i = 0; i < pedidos.length; i++) {
            Pedido p = pedidos[i];

            hilos[i] = new HiloPedido("P-" + p.getId(), () -> {
                try {
                    pago.procesar(p);
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            });
        }
        initAll(hilos);
        joinAll(hilos);
        System.out.println("E1- Finalizado");

    }

    private static void initAll(Thread[] hilos) {
        for (Thread thread : hilos) {
            thread.start();
        }
    }

    private static void joinAll(Thread[] hilos) throws InterruptedException {
        for (Thread thread : hilos) {
            thread.join();
        }
    }
}
