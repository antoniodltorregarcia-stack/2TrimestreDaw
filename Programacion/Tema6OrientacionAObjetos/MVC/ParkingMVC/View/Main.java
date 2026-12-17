package View;

import java.util.Scanner;
import Controller.ControladorParking;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ControladorParking controlador = new ControladorParking();
        int opcion = 0;

        do {
            System.out.println("-------------------------------------------");
            System.out.println("PARKING MUNICIPAL - CONTROL DE VEHICULOS");
            System.out.println("1. Registrar entrada de vehiculo");
            System.out.println("2. Registrar salida de vehiculo (matricula)");
            System.out.println("3. Mostrar lista de vehiculos estacionados (todos)");
            System.out.println("4. Calcular tarifa (matricula y minutos)");
            System.out.println("0. Salir");
            System.out.println("Introduce una opción:");
            
            opcion = sc.nextInt();
            sc.nextLine(); // Limpiar el enter

            switch (opcion) {
                case 0:
                    System.out.println("Saliendo...");
                    break;

                case 1:
                    System.out.println("Introduce la matrícula:");
                    String matricula = sc.nextLine();
                    System.out.println("Introduce la marca:");
                    String marca = sc.nextLine();
                    System.out.println("Introduce el modelo:");
                    String modelo = sc.nextLine();
                    System.out.println("Introduce el día de entrada:");
                    byte dia = sc.nextByte();
                    System.out.println("Introduce el mes de entrada:");
                    byte mes = sc.nextByte();
                    System.out.println("Introduce el año de entrada:");
                    int anio = sc.nextInt();
                    System.out.println("Introduce la hora de entrada:");
                    byte hora = sc.nextByte();
                    System.out.println("Introduce el minuto de entrada:");
                    byte minuto = sc.nextByte();
                    sc.nextLine(); // Limpiar el enter

                    int resultado = controlador.meterVehiculo(matricula, marca, modelo, dia, mes, anio, hora, minuto);

                    if (resultado == 1) {
                        System.out.println("Vehículo registrado correctamente.");
                    } else if (resultado == 0) {
                        System.out.println("El parking está lleno.");
                    } else if (resultado == -1) {
                        System.out.println("Esa matrícula ya está registrada en el parking.");
                    }
                    break;

                case 2:
                    System.out.println("Introduce la matrícula del vehículo que sale:");
                    String matSalida = sc.nextLine();
                    boolean haSalido = controlador.sacarVehiculo(matSalida);

                    if (haSalido) {
                        System.out.println("Vehículo retirado. La plaza queda libre.");
                    } else {
                        System.out.println("No hay ningún vehículo con esa matrícula.");
                    }
                    break;

                case 3:
                    String[] lista = controlador.verListaVehiculos();
                    if (lista.length == 0) {
                        System.out.println("No hay vehículos en el parking.");
                    } else {
                        System.out.println("Lista de vehículos estacionados:");
                        for (int i = 0; i < lista.length; i++) {
                            System.out.println(lista[i]);
                        }
                    }
                    break;

                case 4:
                    System.out.println("Introduce la matrícula:");
                    String matTarifa = sc.nextLine();
                    System.out.println("Introduce los minutos que ha estado:");
                    int minutos = sc.nextInt();
                    sc.nextLine(); // Limpiar el enter

                    float precio = controlador.calcularPrecio(matTarifa, minutos);

                    if (precio == -1) {
                        System.out.println("No se ha encontrado ningún vehículo con esa matrícula.");
                    } else {
                        System.out.println("El total a pagar es: " + precio + " euros.");
                    }
                    break;

                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 0);
    }
}
