import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        ServiceCuenta service = new ServiceCuenta();
        Scanner sc = new Scanner(System.in);

        int opcionPrincipal;

        do {

            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Listar cuentas");
            System.out.println("2. Crear cuenta");
            System.out.println("3. Operaciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcionPrincipal = sc.nextInt();
            sc.nextLine();

            switch (opcionPrincipal) {

                case 1:
                    menuListar(service, sc);
                    break;

                case 2:
                    menuCrear(service, sc);
                    break;

                case 3:
                    menuOperaciones(service, sc);
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcionPrincipal != 0);

        sc.close();
    }

    // SUBMENÚ LISTAR
    private static void menuListar(ServiceCuenta service, Scanner sc) {

        System.out.println("\n--- LISTAR CUENTAS ---");
        System.out.println("1. Ahorro");
        System.out.println("2. Corriente");
        System.out.println("0. Volver");

        int opcion = sc.nextInt();
        sc.nextLine();

        boolean encontrado = false;

        for (Cuenta c : service.listarCuentas()) {

            if (opcion == 1 && c instanceof Ahorro) {
                System.out.println(c);
                encontrado = true;
            }

            if (opcion == 2 && c instanceof Corriente) {
                System.out.println(c);
                encontrado = true;
            }
        }

        if (!encontrado && opcion != 0) {
            System.out.println("No hay cuentas registradas de ese tipo.");
        }
    }

    // SUBMENÚ CREAR
    private static void menuCrear(ServiceCuenta service, Scanner sc) {

        System.out.println("\n--- CREAR CUENTA ---");
        System.out.println("1. Ahorro");
        System.out.println("2. Corriente");
        System.out.println("0. Volver");

        int opcion = sc.nextInt();
        sc.nextLine();

        if (opcion == 0)
            return;

        System.out.print("Numero Cuenta: ");
        String numero = sc.nextLine();

        System.out.print("DNI Cliente: ");
        long dni = sc.nextLong();

        System.out.print("Saldo Inicial: ");
        double saldo = sc.nextDouble();
        sc.nextLine();

        if (opcion == 1) {

            Ahorro ahorro = new Ahorro(numero, dni, saldo);

            if (service.crearCuenta(ahorro)) {
                System.out.println("Cuenta Ahorro creada correctamente.");
            }

        } else if (opcion == 2) {

            Corriente corriente = new Corriente(numero, dni, saldo);

            if (service.crearCuenta(corriente)) {
                System.out.println("Cuenta Corriente creada correctamente.");
            }

        } else {
            System.out.println("Opcion invalida.");
        }
    }

    // SUBMENÚ OPERACIONES
    private static void menuOperaciones(ServiceCuenta service, Scanner sc) {

        System.out.println("\n--- OPERACIONES ---");
        System.out.println("1. Retirar dinero");
        System.out.println("2. Depositar dinero");
        System.out.println("0. Volver");

        int opcion = sc.nextInt();
        sc.nextLine();

        if (opcion == 0)
            return;

        System.out.print("Numero de cuenta: ");
        String numero = sc.nextLine();

        Cuenta cuenta = service.obtenerCuenta(numero);

        if (cuenta == null) {
            System.out.println("Cuenta no encontrada.");
            return;
        }

        System.out.print("Monto: ");
        double monto = sc.nextDouble();
        sc.nextLine();

        if (opcion == 1) {

            cuenta.retirar(monto);

        } else if (opcion == 2) {

            cuenta.depositar(monto);

        } else {
            System.out.println("Opcion invalida.");
        }
    }
}
