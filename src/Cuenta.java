public abstract class Cuenta {

    private String numeroCuenta;
    private long dniCliente;
    private double saldoActual;

    public Cuenta() {
    }

    public Cuenta(String numeroCuenta, long dniCliente, double saldoActual) {
        this.numeroCuenta = numeroCuenta;
        this.dniCliente = dniCliente;
        this.saldoActual = saldoActual;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public long getDniCliente() {
        return dniCliente;
    }

    public double getSaldoActual() {
        return saldoActual;
    }

    public void setSaldoActual(double saldoActual) {
        this.saldoActual = saldoActual;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldoActual += monto;
            System.out.println("Depósito exitoso.");
            System.out.println("Saldo actual: " + saldoActual);
        } else {
            System.out.println("Monto inválido.");
        }
    }

    public abstract void retirar(double monto);
}
