package Controller;

import Model.Parking;
import Model.Vehiculo;

public class ControladorParking {
    private Parking miParking;

    public ControladorParking() {
        // Creamos el parking con 50 plazas
        miParking = new Parking("Parking Los Rubios", "29738AJ", "Los rubios nº34", 50);
    }

    public int meterVehiculo(String matricula, String marca, String modelo, byte dia, byte mes, int anio, byte hora, byte minuto) {
        Vehiculo v = new Vehiculo(matricula, marca, modelo, dia, mes, anio, hora, minuto);
        return miParking.registrarEntrada(v);
    }

    public boolean sacarVehiculo(String matricula) {
        return miParking.registrarSalida(matricula);
    }

    public String[] verListaVehiculos() {
        Vehiculo[] coches = miParking.obtenerVehiculosEstacionados();
        String[] textos = new String[coches.length];

        for (int i = 0; i < coches.length; i++) {
            textos[i] = coches[i].toString();
        }
        return textos;
    }

    public float calcularPrecio(String matricula, int minutos) {
        Vehiculo v = miParking.obtenerVehiculo(matricula);
        if (v == null) {
            return -1; // Indicamos que no se encontró el coche
        }
        return v.getPayment(minutos);
    }
}
