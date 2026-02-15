import java.util.List;

public interface IServiceCuenta {

    List<Cuenta> listarCuentas();

    Cuenta obtenerCuenta(String numeroCuenta);

    boolean crearCuenta(Cuenta cuenta);
}
