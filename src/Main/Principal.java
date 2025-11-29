package Main;


import java.util.Scanner;
import Implementacion.LogicaCajero;
import Model.Clientes;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner lectura = new Scanner(System.in);
        LogicaCajero cajero = new LogicaCajero();
        int opcion = 0;

        do {
            System.out.println("\nBIENVENIDO AL CAJERO");
            System.out.println("1--- Alta cliente");
            System.out.println("2--- Consultar saldo");
            System.out.println("3--- Depósito en efectivo");
            System.out.println("4--- Retiro en efectivo");
            System.out.println("5--- Mostrar todos los clientes");
            System.out.println("6--- Editar cliente");
            System.out.println("7--- Eliminar cliente");
            System.out.println("8--- Salir");

            try {
                opcion = lectura.nextInt();
            } catch (Exception e) {
                System.out.println("Entrada inválida. Debe ser un número.");
                lectura.nextLine();
                continue;
            }

            switch (opcion) {
                case 1:
                    try {
                        System.out.println("Ingrese número de cuenta:");
                        int numCuenta = lectura.nextInt();
                        lectura.nextLine();
                        System.out.println("Ingrese nombre:");
                        String nombre = lectura.nextLine();
                        System.out.println("Ingrese correo:");
                        String correo = lectura.nextLine();
                        Clientes nuevo = new Clientes(numCuenta, nombre, correo, numCuenta, false);
                        cajero.altaCliente(nuevo);
                    } catch (Exception e) {
                        System.out.println("Error al registrar cliente.");
                        lectura.nextLine();
                    }
                    break;

                case 2:
                    try {
                        System.out.println("Ingrese número de cuenta:");
                        int consulta = lectura.nextInt();
                        Clientes cliente = cajero.buscarPorNumCuenta(consulta);
                        if (cliente != null) {
                            System.out.println("Saldo actual: $" + cliente.getSaldo());
                        } else {
                            System.out.println("Cliente no encontrado");
                        }
                    } catch (Exception e) {
                        System.out.println("Error al consultar saldo.");
                        lectura.nextLine();
                    }
                    break;

                case 3:
                    try {
                        System.out.println("Ingrese número de cuenta:");
                        int cuentaDep = lectura.nextInt();
                        System.out.println("Ingrese cantidad a depositar:");
                        float deposito = lectura.nextFloat();
                        cajero.deposito(cuentaDep, deposito);
                    } catch (Exception e) {
                        System.out.println("Error al realizar depósito.");
                        lectura.nextLine();
                    }
                    break;

                case 4:
                    try {
                        System.out.println("Ingrese número de cuenta:");
                        int cuentaRet = lectura.nextInt();
                        System.out.println("Ingrese cantidad a retirar:");
                        float retiro = lectura.nextFloat();
                        cajero.retiro(cuentaRet, retiro);
                    } catch (Exception e) {
                        System.out.println("Error al realizar retiro.");
                        lectura.nextLine();
                    }
                    break;

                case 5:
                    try {
                        System.out.println("--- Lista de clientes ---");
                        for (Clientes c : cajero.mostrarClientes()) {
                            System.out.println(c);
                        }
                    } catch (Exception e) {
                        System.out.println("Error al mostrar clientes.");
                        lectura.nextLine();
                    }
                    break;

                case 6:
                    try {
                        System.out.println("Ingrese número de cuenta a editar:");
                        int cuentaEdit = lectura.nextInt();
                        lectura.nextLine();
                        System.out.println("Ingrese nuevo nombre:");
                        String nuevoNombre = lectura.nextLine();
                        System.out.println("Ingrese nuevo correo:");
                        String nuevoCorreo = lectura.nextLine();
                        cajero.editarCliente(cuentaEdit, nuevoNombre, nuevoCorreo);
                    } catch (Exception e) {
                        System.out.println("Error al editar cliente.");
                        lectura.nextLine();
                    }
                    break;

                case 7:
                    try {
                        System.out.println("Ingrese número de cuenta a eliminar:");
                        int cuentaDel = lectura.nextInt();
                        cajero.eliminarCliente(cuentaDel);
                    } catch (Exception e) {
                        System.out.println("Error al eliminar cliente.");
                        lectura.nextLine();
                    }
                    break;

                case 8:
                    System.out.println("Gracias por usar el cajero");
                    break;

                default:
                    System.out.println("Opción inválida");
                    break;
            }
        } while (opcion < 8);
    }
		

}


