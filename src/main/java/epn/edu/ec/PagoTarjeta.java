package epn.edu.ec;

public class PagoTarjeta extends MetodoPago {
    private String numeroTarjeta;
    private String banco;

    public PagoTarjeta(String titular, double monto, String numeroTarjeta, String banco) {
        super(monto, titular);
        this.numeroTarjeta = numeroTarjeta;
        this.banco = banco;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    @Override
    public boolean procesarPago() {
        return getMonto() <= 5000;
    }

    @Override
    public String generarComprobante() {
        return "Pago con tarjeta ****" + numeroTarjeta + " - Banco: " + banco;
    }

    @Override
    public String getTipoMetodo() {
        return "Tarjeta";
    }
}