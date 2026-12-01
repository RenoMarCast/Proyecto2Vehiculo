package modelo;

public class Camion extends Vehiculo {
    public Camion() {
    }
    private double toneladasCarga;

    public Camion(String placa, String marca, double kilometraje,
                  double toneladasCarga) {
        super(placa, marca, kilometraje);
        this.toneladasCarga = toneladasCarga;
    }

    public double getToneladasCarga() {
        return toneladasCarga;
    }

    public void setToneladasCarga(double toneladasCarga) {
        this.toneladasCarga = toneladasCarga;
    }

    @Override
    public double calcularCostoOperativo() {
        return (kilometraje * 2.5) + (toneladasCarga * 150);
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nToneladas de carga: " + toneladasCarga;
    }
}
//Hola mundo