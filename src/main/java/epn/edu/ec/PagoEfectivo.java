package epn.edu.ec;

public class PagoEfectivo extends MetodoPago {
    private double montoRecibido;

    public PagoEfectivo(String titular, double monto, double montoRecibido) {
        super(monto, titular);
        setMontoRecibido(montoRecibido);
    }

    public double getMontoRecibido() {
        return montoRecibido;
    }

    public void setMontoRecibido(double montoRecibido) {
        if (montoRecibido >= getMonto()) {
            this.montoRecibido = montoRecibido;
        } else {
            System.out.println("Error: El monto recibido debe ser mayor o igual al monto a pagar.");
            this.montoRecibido = getMonto();
        }
    }

    public double calcularCambio() {
        return montoRecibido - getMonto();
    }

    @Override
    public void mostrarResumen() {
        super.mostrarResumen();
        System.out.printf("Recibido: $%,.2f%n", montoRecibido);
        System.out.printf("Cambio: $%,.2f%n", calcularCambio());
    }

    @Override
    public boolean procesarPago() {
        return true;
    }

    @Override
    public String generarComprobante() {
        return String.format("Pago en efectivo - Recibido: $%,.2f - Cambio: $%,.2f",
                montoRecibido, calcularCambio());
    }

    @Override
    public String getTipoMetodo() {
        return "Efectivo";
    }
}
