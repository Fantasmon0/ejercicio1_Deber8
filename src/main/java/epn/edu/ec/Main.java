package epn.edu.ec;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MetodoPago pago1 = new PagoTarjeta("Juan Pérez", 450.00, "1234", "Pichincha");
        MetodoPago pago2 = new PagoTarjeta("Ana García", 6000.00, "5678", "Produbanco");
        MetodoPago pago3 = new PagoEfectivo("María López", 35.50, 50.00);
        MetodoPago pago4 = new PagoEfectivo("Carlos Ruiz", 80.00, 100.00);
        MetodoPago pago5 = new PagoTransferencia("Pedro Sánchez", 8500.00, "123456", "Guayaquil");
        MetodoPago pago6 = new PagoTransferencia("Laura Martínez", 12000.00, "654321", "Internacional");
        MetodoPago[] pagos = {pago1, pago2, pago3, pago4, pago5, pago6};

        int aprobados = 0;
        int rechazados = 0;
        double montoAprobados = 0;
        double montoRechazados = 0;

        double totalTarjeta = 0;
        double totalEfectivo = 0;
        double totalTransferencia = 0;

        System.out.println("=== PROCESANDO PAGOS ===");

        for (int i = 0; i < pagos.length; i++) {
            MetodoPago actual = pagos[i];
            System.out.println("Pago " + (i + 1) + ": " + actual.getTipoMetodo());
           actual.mostrarResumen();

            if (actual.procesarPago()) {
                System.out.println("Estado: ✓ APROBADO");
                if (!actual.getTipoMetodo().equals("Efectivo")) {
                    System.out.println("Comprobante: " + actual.generarComprobante());
                }
                aprobados++;
                montoAprobados += actual.getMonto();

                switch (actual.getTipoMetodo()) {
                    case "Tarjeta":
                        totalTarjeta += actual.getMonto();
                        break;
                    case "Efectivo":
                        totalEfectivo += actual.getMonto();
                        break;
                    case "Transferencia":
                        totalTransferencia += actual.getMonto();
                        break;
                }
            } else {
                System.out.println("Estado: X RECHAZADO (Monto excede límite)");
                rechazados++;
                montoRechazados += actual.getMonto();
            }
            System.out.println("------------------------------");
        }

        System.out.println("=== RESUMEN ===");
        System.out.println("Total pagos procesados: " + (aprobados + rechazados));
        System.out.printf("Pagos aprobados: %d ($%,.2f)%n", aprobados, montoAprobados);
        System.out.printf("Pagos rechazados: %d ($%,.2f)%n", rechazados, montoRechazados);
        System.out.println("Monto por tipo de método:");
        System.out.printf("- Tarjeta: $%,.2f%n", totalTarjeta);
        System.out.printf("- Efectivo: $%,.2f%n", totalEfectivo);
        System.out.printf("- Transferencia: $%,.2f%n", totalTransferencia);
    }
    }

