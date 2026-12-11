package sincronizacion;

public class HiloDeReserva extends Thread {
    private final Reserva reserva;

    public HiloDeReserva(String nombre,Reserva reserva){
        super(nombre);
        this.reserva = reserva;
    }
    @Override
    public void run() {
        //todos los hilos utilizaran el mismo recurso compartido
        boolean resultado = reserva.reservar();
        System.out.println(getName() + " -> Resultado " + (resultado ? " completado" : "sin completar"));
    }
}
