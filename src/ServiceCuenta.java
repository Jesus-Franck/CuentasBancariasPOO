import java.util.ArrayList;
import java.util.List;

public class ServiceCuenta implements IServiceCuenta {

    private List<Cuenta> cuentas = new ArrayList<>();

    @Override
    public List<Cuenta> listarCuentas() {
        return cuentas;
    }

    @Override
    public Cuenta obtenerCuenta(String numeroCuenta) {
        for (Cuenta cuenta : cuentas) {
            if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
                return cuenta;
            }
        }
        return null;
    }

    @Override
    public boolean crearCuenta(Cuenta cuenta) {

        if (obtenerCuenta(cuenta.getNumeroCuenta()) != null) {
            System.out.println("Ya existe una cuenta con ese número.");
            return false;
        }

        cuentas.add(cuenta);
        return true;
    }
}
