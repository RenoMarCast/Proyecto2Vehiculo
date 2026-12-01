package modelo;

public abstract class Vehiculo {
    public Vehiculo() {
    }
    protected String placa;
    protected String marca;
    protected double kilometraje;

    public Vehiculo(String placa, String marca, double kilometraje) {
        this.placa = placa;
        this.marca = marca;
        this.kilometraje = kilometraje;
    }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public double getKilometraje() { return kilometraje; }
    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    public abstract double calcularCostoOperativo();

    @Override
    public String toString() {
        return "Placa: " + placa
                + "\nMarca: " + marca
                + "\nKilometraje: " + kilometraje + " km";
    }
}