
public class TransferenciaEnBanco extends MetodoDePago {
    public TransferenciaEnBanco(int idPago, double monto) {
        super(idPago, monto);
    }

    @Override
    public void procesarPago() {
        System.out.println("Procesando pago con Transferencia Bancaria");
        System.out.println("ID Pago: " + idPago);
        System.out.println("Monto: $" + monto);
    }
}
