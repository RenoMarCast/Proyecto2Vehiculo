package Vista;

import Vista.TJOption;

// VISTA - solo pide y muestra datos, sin reglas del negocio
public class VistaVehiculo {

    public String mostrarMenu() {
        return TJOption.listaDesplegable(
                "Registrar camión,Registrar furgoneta,Buscar vehículo,"
                        + "Eliminar vehículo,Listar todos,Salir");
    }

    // La diapositiva pide la validación de placa en la vista
    public boolean validarPlaca(String placa) {
        String L = "[A-HJ-NPR-Z]"; // sin I, O, Q, Ñ
        return placa.matches(L + "{2}-\\d{4}-" + L)          // AA-0001-A
                || placa.matches(L + "{2}-\\d{4,5}")         // AA-0001 / AA-00001
                || placa.matches("\\d-" + L + "{3}-\\d{2}" + L); // 1-ABC-12D
    }

    public String pedirPlaca() {
        while (true) {
            String placa = TJOption.leerString("Placa (ej. AA-0001-A)").toUpperCase();
            if (validarPlaca(placa)) {
                return placa;
            }
            TJOption.imprimeError("Placa no válida.");
        }
    }

    public String pedirMarca() {
        return TJOption.leerNombre("Marca");
    }

    public double pedirKilometraje() {
        return TJOption.leerDoubleRango("Kilometraje", 0, 1000000);
    }

    public double pedirToneladas() {
        String res;
        do {
            res = TJOption.listaDesplegable("3.5,7.5,12,18");
        } while (res.equals("Salir")); // cerrar la ventana no cuenta como elección
        return Double.parseDouble(res);
    }

    public boolean pedirRefrigerada() {
        return TJOption.siNo("¿Es refrigerada?") == 0; // 0 = Sí
    }

    public void mostrarMensaje(String mensaje) {
        TJOption.imprimirDatos(mensaje);
    }

    public void mostrarError(String mensaje) {
        TJOption.imprimeError(mensaje);
    }
}