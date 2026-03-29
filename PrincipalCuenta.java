import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Cuenta> cuentas = new ArrayList<>();
        int actual = -1;
        
        boolean salir = false;
        while(!salir) {
            System.out.println("\nMenu principal");
            System.out.println("1) Crear cuenta");
            System.out.println("2) Conocer cantidad de cuentas creadas");
            System.out.println("3) Listar cuentas");
            System.out.println("4) Seleccionar cuenta actual");
            System.out.println("5) Asignar nombre de cuenta habiente");
            System.out.println("6) Depositar");
            System.out.println("7) Retirar");
            System.out.println("8) Consultar saldo");
            System.out.println("9) Consultar estado de cuenta");
            System.out.println("10) Salir");
            System.out.print("Opcion: ");
            String op = sc.nextLine().trim();
            
            switch (op) {
                case "1":
                    System.out.print("Ingrese saldo inicial: ");
                    double saldo = Double.parseDouble(sc.nextLine());
                    
                    System.out.print("Ingrese nombre (enter para omitir): ");
                    String nombre = sc.nextLine();
                    
                    Cuenta c;
                    if (nombre.isEmpty()){
                        c = new Cuenta(saldo);
                    } else {
                        c = new Cuenta(nombre, saldo);
                    }
                    
                    cuentas.add(c);
                    actual = cuentas.size() - 1;
                    
                    System.out.println("Cuenta creada y seleccionada como actual.");
                    break;
                    
                case "2":
                    System.out.println("Cantidad de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;
                    
                case "3":
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas");
                    } else {
                        for (int i = 0; i < cuentas.size(); i++) {
                            System.out.println("Indice: " + i);
                            System.out.println(cuentas.get(i).toString());
                        }
                    }
                    break;
                    
                case"4":
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas");
                        break;
                    }
                    
                    System.out.print("Ingrese el indice de la cuenta: ");
                    String input = sc.nextLine();
                    
                    try {
                        int idx = Integer.parseInt(input);
                        
                        if (idx >= 0 && idx < cuentas.size()) {
                            actual = idx;
                            System.out.println("Cuenta seleccionada correctamente");
                        } else {
                            System.out.println("Indice fuera de rango");
                        }
                    
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada invalida");
                    }
                    
                    break;
                    
                 case "5":
                    if (actual < 0 || cuentas.isEmpty()) {
                         System.out.println("Debe crear y seleccionar una cuenta primero");
                         break;
                    }
                    
                    System.out.print("Ingrese el nombre de la cuenta habiente: ");
                    String nuevoNombre = sc.nextLine();
                    
                    cuentas.get(actual).setNombreCuentaHabiente(nuevoNombre);
                    
                    System.out.println("Nombre asignado correctamente");
                    break;
                    
                case "6":
                    if (actual < 0 || cuentas.isEmpty() ){
                        System.out.println("Debe crear y seleccionar una cuenta primero");
                        break;
                    }
                    
                    System.out.print("Ingrese el monto a depositar:");
                    String textoMonto = sc.nextLine();
                    
                    try {
                        double monto = Double.parseDouble(textoMonto);
                        if (monto <= 0) {
                            System.out.println("El monto debe ser mayor a 0");
                        } else {
                            double saldoActualizado = cuentas.get(actual).depositar(monto);
                            System.out.println("Depósito realizado. Saldo actual: " + saldoActualizado);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Monto invalido");
                    }
                    
                    break;
                    
                case "7":
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero.");
                        break;
                    }
                
                    System.out.print("Ingrese el monto a retirar: ");
                    String textoMontoRetiro = sc.nextLine();
                
                    try {
                        double monto = Double.parseDouble(textoMontoRetiro);
                        Cuenta cuentaActual = cuentas.get(actual);
                        
                        if (monto <= 0) {
                            System.out.println("El monto debe ser mayor a 0");
                        } else if (monto > cuentaActual.getSaldo()) {
                            System.out.println("Fondos insuficientes");
                        } else {
                            double saldoActualizado = cuentaActual.retirar(monto);
                            System.out.println("Retiro realizado. Saldo actual: " + saldoActualizado);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Monto inválido.");
                    }
                
                    break;
                case "8":
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero");
                        break;
                    }
                    
                    double saldoActual = cuentas.get(actual).getSaldo();
                    System.out.println("Saldo actual: " + saldoActual);
                    break;
                    
                case "9":
                    if (actual < 0 || cuentas.isEmpty()) {
                        System.out.println("Debe crear y seleccionar una cuenta primero");
                        break;
                    }
                
                    System.out.println(cuentas.get(actual));
                    break;
                    
                case "10":
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}