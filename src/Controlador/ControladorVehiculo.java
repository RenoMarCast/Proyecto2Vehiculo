package Controlador;

import java.util.ArrayList;
import modelo.Camion;
import modelo.Flotilla;
import modelo.Furgoneta;
import modelo.GestionFlotilla;
import modelo.Vehiculo;
import Vista.VistaVehiculo;

public class ControladorVehiculo {

    private VistaVehiculo vista;
    private GestionFlotilla flotilla = new Flotilla();

    public ControladorVehiculo(VistaVehiculo vista) {
        this.vista = vista;
    }

    public void iniciar() {
        String opcion;
        do {
            opcion = vista.mostrarMenu();

            switch (opcion) {
                case "Registrar camión":
                    registrar(new Camion());
                    break;
                case "Registrar furgoneta":
                    registrar(new Furgoneta());
                    break;
                case "Buscar vehículo":
                    buscarVehiculo();
                    break;
                case "Eliminar vehículo":
                    eliminarVehiculo();
                    break;
                case "Listar todos":
                    listarVehiculos();
                    break;
                case "Salir":
                    vista.mostrarMensaje("Programa terminado.");
                    break;
            }
        } while (!opcion.equals("Salir"));
    }

    private void registrar(Vehiculo nuevo) {
        String placa = vista.pedirPlaca();
        while (flotilla.buscarRepetido(placa)) {
            vista.mostrarError("Esa placa ya está registrada.");
            placa = vista.pedirPlaca();
        }
        nuevo.setPlaca(placa);

        boolean correcto;
        do {
            try {
                nuevo.setMarca(vista.pedirMarca());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        do {
            try {
                nuevo.setKilometraje(vista.pedirKilometraje());
                correcto = true;
            } catch (IllegalArgumentException e) {
                vista.mostrarError(e.getMessage());
                correcto = false;
            }
        } while (!correcto);

        if (nuevo instanceof Camion) {
            ((Camion) nuevo).setToneladasCarga(vista.pedirToneladas());
        } else if (nuevo instanceof Furgoneta) {
            ((Furgoneta) nuevo).setEsRefrigerada(vista.pedirRefrigerada());
        }

        if (flotilla.anadir(nuevo)) {
            vista.mostrarMensaje("Vehículo registrado correctamente.");
        } else {
            vista.mostrarError("No se pudo registrar.");
        }
    }

    private void buscarVehiculo() {
        Vehiculo v = flotilla.buscar(vista.pedirPlaca());
        if (v == null) {
            vista.mostrarError("Vehículo no encontrado.");
        } else {
            vista.mostrarMensaje(datos(v));
        }
    }

    private void eliminarVehiculo() {
        if (flotilla.eliminar(vista.pedirPlaca())) {
            vista.mostrarMensaje("Vehículo eliminado.");
        } else {
            vista.mostrarError("Vehículo no encontrado.");
        }
    }

    private void listarVehiculos() {
        ArrayList lista = flotilla.listarTodos();
        if (lista.isEmpty()) {
            vista.mostrarError("No hay vehículos registrados.");
            return;
        }
        String texto = "";
        for (Object elemento : lista) {
            texto += datos((Vehiculo) elemento) + "\n\n";
        }
        vista.mostrarMensaje(texto);
    }

    private String datos(Vehiculo v) {
        return "===== " + v.getClass().getSimpleName() + " =====\n"
                + v.toString()
                + "\nCOSTO OPERATIVO: $" + v.calcularCostoOperativo();
    }
}