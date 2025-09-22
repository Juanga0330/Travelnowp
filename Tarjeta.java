public class Tarjeta extends MetodoDePago {
    
    public Tarjeta(int idPago, double monto) {
        super(idPago, monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago con Tarjeta de Crédito");
        System.out.println("ID Pago: " + idPago);
        System.out.println("Monto: $" + monto);
    }
}



