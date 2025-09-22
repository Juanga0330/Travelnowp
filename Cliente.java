import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private int id;
    private String nombre;
    private String correo;
    private String telefono;
    private List<Reserva> reservas;

    public Cliente(int id, String nombre, String correo, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.reservas = new ArrayList<>();
    }

    public void registrarReserva() {
        System.out.println("Registrando nueva reserva para: " + nombre);
    }

    public void mostrarReservas() {
        System.out.println("Mostrando reservas de: " + nombre);
        for (Reserva reserva : reservas) {
            reserva.mostrarReserva();
        }
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getCorreo() { return correo; }
    public String getTelefono() { return telefono; }
}