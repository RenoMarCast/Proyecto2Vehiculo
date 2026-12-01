package modelo;

public class Furgoneta extends Vehiculo {
    public Furgoneta() {
    }
    private boolean esRefrigerada;


    public Furgoneta(String placa, String marca, double kilometraje,
                     boolean esRefrigerada) {
        super(placa, marca, kilometraje);
        this.esRefrigerada = esRefrigerada;
    }

    public boolean isEsRefrigerada() {
        return esRefrigerada;
    }

    public void setEsRefrigerada(boolean esRefrigerada) {
        this.esRefrigerada = esRefrigerada;
    }

    @Override
    public double calcularCostoOperativo() {
        return (kilometraje * 1.8) + (esRefrigerada ? 300 : 100);
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nRefrigerada: " + (esRefrigerada ? "Sí" : "No");
    }
}