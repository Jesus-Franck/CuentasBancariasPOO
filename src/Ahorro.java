import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Ahorro extends Cuenta {

    private LocalDateTime fechaCreacion;

    public Ahorro() {
        super();
        this.fechaCreacion = LocalDateTime.now();
    }

    public Ahorro(String numeroCuenta, long dniCliente, double saldoActual) {
        super(numeroCuenta, dniCliente, saldoActual);
        this.fechaCreacion = LocalDateTime.now();
    }

    @Override
    public void retirar(double monto) {

        if (monto <= 0) {
            System.out.println("Monto inválido.");
            return;
        }

        if (monto <= getSaldoActual()) {

            setSaldoActual(getSaldoActual() - monto);

            System.out.println("Retiro exitoso.");
            System.out.println("Valor retirado: " + monto);
            System.out.println("Saldo restante: " + getSaldoActual());

        } else {
            System.out.println("Saldo insuficiente.");
        }
    }

    @Override
    public String toString() {

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm a");

        return "Cuenta Ahorro {" +
                "numeroCuenta='" + getNumeroCuenta() + '\'' +
                ", dniCliente=" + getDniCliente() +
                ", saldoActual=" + getSaldoActual() +
                ", fechaCreacion=" + fechaCreacion.format(formatter) +
                '}';
    }
}
