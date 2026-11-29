package epn.edu.ec;

public abstract class MetodoPago {
    private String titular;
    private double monto;

    public MetodoPago(double monto, String titular) {
        setMonto(monto);
        this.titular = titular;
    }

    public String getTitular() {
        return titular;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        if (monto > 0){
            this.monto = monto;
        } else{
            System.out.println("Error. El monto debe de ser mayo a 0.");
        }
    }
    public void mostrarResumen() {
        System.out.println("Titular: " + titular);
        System.out.printf("Monto: $%,.2f%n", monto);
    }
    public abstract boolean procesarPago();
    public abstract String generarComprobante();
    public abstract String getTipoMetodo();
}
