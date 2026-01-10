package vehiculos;

/*
 * ABSTRACCIÓN:
 * Representa un vehículo genérico.
 * No se puede instanciar directamente.
 */
public abstract class vehiculo {

    protected String marca;
    protected double kilometraje;

    /*
     * ENCAPSULAMIENTO:
     * Inicialización obligatoria mediante constructor.
     */
    public vehiculo(String marca, double kilometraje) {
        this.marca = marca;
        this.kilometraje = kilometraje;
    }

    /*
     * POLIMORFISMO:
     * Cada tipo de vehículo define su cantidad de ruedas.
     */
    public abstract int getRuedas();

    public double getKilometraje() {
        return kilometraje;
    }

    @Override
    public String toString() {
        return "Marca: " + marca +
               ", Kilometraje: " + kilometraje +
               ", Ruedas: " + getRuedas();
    }
}
