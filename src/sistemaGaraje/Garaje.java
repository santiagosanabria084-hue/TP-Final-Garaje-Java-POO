package sistemaGaraje;

import vehiculos.vehiculo;
import java.util.ArrayList;

/*
 * COMPOSICIÓN:
 * Garaje contiene una colección de Vehiculo.
 */
public class Garaje {

    private int capacidadMaxima;
    private double precioPorRueda;

    private ArrayList<vehiculo> vehiculos;

    public Garaje(int capacidadMaxima, double precioPorRueda) {
        this.capacidadMaxima = capacidadMaxima;
        this.precioPorRueda = precioPorRueda;
        vehiculos = new ArrayList<>();
    }

    public void ingresarVehiculo(vehiculo v) {
        if (vehiculos.size() < capacidadMaxima) {
            vehiculos.add(v);
            System.out.println("Vehículo ingresado correctamente");
        } else {
            System.out.println("No hay lugar disponible en el garaje");
        }
    }

    public void retirarVehiculo(vehiculo v) {
        vehiculos.remove(v);
    }

    public int getCantidadVehiculos() {
        return vehiculos.size();
    }

    public double calcularPrecioTotalCambioRuedas() {
        int totalRuedas = 0;
        for (vehiculo v : vehiculos) {
            totalRuedas += v.getRuedas();
        }
        return totalRuedas * precioPorRueda;
    }

    public double calcularKilometrajePromedio() {
        if (vehiculos.isEmpty()) return 0;

        double totalKm = 0;
        for (vehiculo v : vehiculos) {
            totalKm += v.getKilometraje();
        }
        return totalKm / vehiculos.size();
    }

    public void mostrarInformacionGeneral() {
        System.out.println("----- INFORMACIÓN DEL GARAJE -----");
        System.out.println("Capacidad máxima: " + capacidadMaxima);
        System.out.println("Vehículos actuales: " + getCantidadVehiculos());
        System.out.println("Precio total cambio de ruedas: $" + calcularPrecioTotalCambioRuedas());
        System.out.println("Kilometraje promedio: " + calcularKilometrajePromedio());
        System.out.println("---------------------------------");
    }

    public void mostrarVehiculos() {
        for (vehiculo v : vehiculos) {
            System.out.println(v);
        }
    }
}
