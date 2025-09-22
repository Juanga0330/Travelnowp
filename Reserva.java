import java.util.ArrayList;
import java.util.List;

public class Reserva {
    private int idReserva;
    private String fechaReserva;
    private String fechaViaje;
    private List<PaqueteDeViaje> paquetes;
    private double costoTotal;

    public Reserva(int idReserva, String fechaReserva, String fechaViaje) {
        this.idReserva = idReserva;
        this.fechaReserva = fechaReserva;
        this.fechaViaje = fechaViaje;
        this.paquetes = new ArrayList<>();
        this.costoTotal = 0;
    }

    public void agregarPaquete(PaqueteDeViaje paquete) {
        paquetes.add(paquete);
        costoTotal += paquete.getPrecioBase();
    }

    public void calcularCosto() {
        costoTotal = 0;
        for (PaqueteDeViaje p : paquetes) {
            costoTotal += p.getPrecioBase();
        }
    }

    public void mostrarReserva() {
        System.out.println("ID Reserva: " + idReserva);
        System.out.println("Fecha Reserva: " + fechaReserva);
        System.out.println("Fecha Viaje: " + fechaViaje);
        System.out.println("Costo Total: $" + costoTotal);
    }

    public int getIdReserva() { return idReserva; }
    public double getCostoTotal() { return costoTotal; }
}