package vehiculos;

public class Camioneta extends vehiculo {

    private double capacidadCarga;

    public Camioneta(String marca, double kilometraje, double capacidadCarga) {
        super(marca, kilometraje);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public int getRuedas() {
        return 4;
    }

    @Override
    public String toString() {
        return "Camioneta -> " + super.toString() +
               ", Capacidad de carga: " + capacidadCarga + "kg";
    }
}
