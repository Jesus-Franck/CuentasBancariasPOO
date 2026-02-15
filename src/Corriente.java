public class Corriente extends Cuenta {

    private static final double IMPUESTO = 0.004;

    public Corriente() {
        super();
    }

    public Corriente(String numeroCuenta, long dniCliente, double saldoActual) {
        super(numeroCuenta, dniCliente, saldoActual);
    }

    @Override
    public void retirar(double monto) {

        if (monto <= 0) {
            System.out.println("Monto inválido.");
            return;
        }

        double impuestoCalculado = monto * IMPUESTO;
        double totalDescuento = monto + impuestoCalculado;

        if (totalDescuento <= getSaldoActual()) {

            setSaldoActual(getSaldoActual() - totalDescuento);

            System.out.println("Retiro exitoso.");
            System.out.println("Valor retirado: " + monto);
            System.out.println("Impuesto 4x1000 aplicado: " + impuestoCalculado);
            System.out.println("Total descontado: " + totalDescuento);
            System.out.println("Saldo restante: " + getSaldoActual());

        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    @Override
    public String toString() {
        return "Cuenta Corriente {" +
                "numeroCuenta='" + getNumeroCuenta() + '\'' +
                ", dniCliente=" + getDniCliente() +
                ", saldoActual=" + getSaldoActual() +
                ", impuesto=4x1000" +
                '}';
    }
}

