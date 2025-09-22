public abstract class MetodoDePago {


    protected int idPago;
    protected double monto;

    public MetodoDePago(int idPago, double monto) {
        this.idPago = idPago;
        this.monto = monto;
    }

    public abstract void procesarPago();

    public int getIdPago() { return idPago; }
    public double getMonto() { return monto; }
}


