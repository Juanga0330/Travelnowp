public class PaqueteDeViaje {
    private int idPaquete;
    private String destino;
    private double precioBase;
    private int cantidadDisponible;

    public PaqueteDeViaje(int idPaquete, String destino, double precioBase, int cantidadDisponible) {
        this.idPaquete = idPaquete;
        this.destino = destino;
        this.precioBase = precioBase;
        this.cantidadDisponible = cantidadDisponible;
    }

    public void descontarDisponibilidad() {
        System.out.println("Descontando disponibilidad del paquete: " + destino);
        if (cantidadDisponible > 0) {
            cantidadDisponible--;
        }
    }

    public void mostrarPaquete() {
        System.out.println("ID Paquete: " + idPaquete);
        System.out.println("Destino: " + destino);
        System.out.println("Precio Base: $" + precioBase);
        System.out.println("Cantidad Disponible: " + cantidadDisponible);
    }

    public int getIdPaquete() { return idPaquete; }
    public String getDestino() { return destino; }
    public double getPrecioBase() { return precioBase; }
    public int getCantidadDisponible() { return cantidadDisponible; }
}