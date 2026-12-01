package modelo;
import java.util.ArrayList;
public interface GestionFlotilla {
    boolean anadir(Vehiculo v);
    Vehiculo buscar(String placa);
    boolean buscarRepetido(String placa);
    boolean eliminar(String placa);
    ArrayList listarTodos();
}