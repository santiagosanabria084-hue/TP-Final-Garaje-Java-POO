package vehiculos;

public class CasaRodante extends vehiculo {

    private boolean tieneBanio;

    public CasaRodante(String marca, double kilometraje, boolean tieneBanio) {
        super(marca, kilometraje);
        this.tieneBanio = tieneBanio;
    }

    @Override
    public int getRuedas() {
        return 4;
    }

    @Override
    public String toString() {
        return "Casa Rodante -> " + super.toString() +
               ", Baño: " + (tieneBanio ? "Si" : "No");
    }
}
