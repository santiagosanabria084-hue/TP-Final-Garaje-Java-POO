package vehiculos;

public class Moto extends vehiculo {

    private int cilindrada;

    public Moto(String marca, double kilometraje, int cilindrada) {
        super(marca, kilometraje);
        this.cilindrada = cilindrada;
    }

    @Override
    public int getRuedas() {
        return 2;
    }

    @Override
    public String toString() {
        return "Moto -> " + super.toString() +
               ", Cilindrada: " + cilindrada + "cc";
    }
}
