package vehiculos;

public class Camion extends vehiculo {

    private int ejes;

    public Camion(String marca, double kilometraje, int ejes) {
        super(marca, kilometraje);
        this.ejes = ejes;
    }

    @Override
    public int getRuedas() {
        return ejes * 2;
    }

    @Override
    public String toString() {
        return "Camion -> " + super.toString() +
               ", Ejes: " + ejes;
    }
}
