package Vista;

import javax.swing.JOptionPane;

public class VistaVehiculo {

    public String mostrarMenu() {
        String[] opciones = {"Registrar camión", "Registrar furgoneta",
                "Buscar vehículo", "Eliminar vehículo", "Listar todos", "Salir"};
        Object opcion = JOptionPane.showInputDialog(null, "Elige una opción:",
                "Menú", JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
        return opcion == null ? "Salir" : opcion.toString();
    }

    private String pedirTexto(String mensaje) {
        String texto = JOptionPane.showInputDialog(mensaje);
        return texto == null ? "" : texto.trim();
    }

    public boolean validarPlaca(String placa) {
        return placa != null && placa.matches("[A-Z]{3}-\\d{3,4}");
    }

    public String pedirPlaca() {
        String placa = pedirTexto("Placa (ej. ABC-123):").toUpperCase();
        while (!validarPlaca(placa)) {
            mostrarError("Placa no válida.");
            placa = pedirTexto("Placa (ej. ABC-123):").toUpperCase();
        }
        return placa;
    }

    public String pedirMarca() {
        return pedirTexto("Marca:");
    }

    public double pedirKilometraje() {
        try {
            return Double.parseDouble(pedirTexto("Kilometraje:"));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Escribe un número válido.");
        }
    }

    public double pedirToneladas() {
        Double[] lista = {3.5, 7.5, 12.0, 18.0};
        Object opcion;
        do {
            opcion = JOptionPane.showInputDialog(null, "Toneladas de carga:",
                    "Camión", JOptionPane.QUESTION_MESSAGE, null, lista, lista[0]);
        } while (opcion == null);
        return (Double) opcion;
    }

    public boolean pedirRefrigerada() {
        return JOptionPane.showConfirmDialog(null, "¿Es refrigerada?",
                "Furgoneta", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error",
                JOptionPane.ERROR_MESSAGE);
    }
}