package modelo;

import java.util.ArrayList;

public class Flotilla implements GestionFlotilla {

    private ArrayList<Vehiculo> vehiculos = new ArrayList<>();

    @Override
    public boolean anadir(Vehiculo v) {
        if (v == null || buscarRepetido(v.getPlaca())) {
            return false;
        }
        return vehiculos.add(v);
    }

    @Override
    public Vehiculo buscar(String placa) {
        for (Vehiculo v : vehiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    @Override
    public boolean buscarRepetido(String placa) {
        return buscar(placa) != null;
    }

    @Override
    public boolean eliminar(String placa) {
        Vehiculo v = buscar(placa);
        return v != null && vehiculos.remove(v);
    }

    @Override
    public ArrayList listarTodos() {
        return new ArrayList<>(vehiculos);
    }
}