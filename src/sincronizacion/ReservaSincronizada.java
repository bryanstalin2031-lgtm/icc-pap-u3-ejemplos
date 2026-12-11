package sincronizacion;

public class ReservaSincronizada extends Reserva {

    public ReservaSincronizada(int disponibilidad) {
        super(disponibilidad);
    }

    @Override
    public synchronized boolean reservar() {
        // El hilo adquiere automaticamnete el Monitor this
        // Ningun otro puede adquirirlo
        // es decir mientra este metodo este en ejecucion
        // se logra adicionando synchronized al metodo
        return super.reservar();
    }

}
