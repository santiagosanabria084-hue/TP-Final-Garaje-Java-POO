package vehiculos;

public class Auto extends vehiculo {

    private int puertas;

    public Auto(String marca, double kilometraje, int puertas) {
        super(marca, kilometraje);
        this.puertas = puertas;
    }

    @Override
    public int getRuedas() {
        return 4;
    }

    @Override
    public String toString() {
        return "Auto -> " + super.toString() +
               ", Puertas: " + puertas;
    }
}
