package Model;

public class Parking {
    private Vehiculo[] plazas;
    private String nombre;
    private String codigo;
    private String direccion;
    
    public Parking(String nombre, String codigo, String direccion, int numeroPlazas) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.direccion = direccion;
        this.plazas = new Vehiculo[numeroPlazas];
    }

    // 1. Registrar entrada (+1 si hay hueco, 0 si está lleno, -1 si ya existe)
    public int registrarEntrada(Vehiculo v) {
        // Primero miramos si ya está dentro
        if (obtenerVehiculo(v.getMatricula()) != null) {
            return -1;
        }

        // Buscamos el primer hueco libre (null)
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] == null) {
                plazas[i] = v;
                return 1;
            }
        }

        // Si termina el bucle y no había huecos, está lleno
        return 0;
    }

    // 2. Registrar salida (deja la plaza en null y devuelve true o false)
    public boolean registrarSalida(String matricula) {
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] != null && plazas[i].getMatricula().equalsIgnoreCase(matricula)) {
                plazas[i] = null;
                return true;
            }
        }
        return false;
    }

    // 3. Devolver un array solo con los vehículos estacionados
    public Vehiculo[] obtenerVehiculosEstacionados() {
        int contador = 0;
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] != null) {
                contador++;
            }
        }

        Vehiculo[] lista = new Vehiculo[contador];
        int posicion = 0;
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] != null) {
                lista[posicion] = plazas[i];
                posicion++;
            }
        }
        return lista;
    }

    // 4. Buscar un vehículo por matrícula sin sacarlo del parking
    public Vehiculo obtenerVehiculo(String matricula) {
        for (int i = 0; i < plazas.length; i++) {
            if (plazas[i] != null && plazas[i].getMatricula().equalsIgnoreCase(matricula)) {
                return plazas[i];
            }
        }
        return null;
    }
}
