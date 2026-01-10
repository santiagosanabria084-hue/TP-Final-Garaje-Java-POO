package sistemaGaraje;

import vehiculos.*;

public class GarajeTest {

    public static void main(String[] args) {

        Garaje garaje = new Garaje(5, 1000);

        garaje.ingresarVehiculo(new Auto("Toyota", 120000, 4));
        garaje.ingresarVehiculo(new Moto("Honda", 30000, 250));
        garaje.ingresarVehiculo(new Camioneta("Ford", 80000, 1000));
        garaje.ingresarVehiculo(new Camion("Scania", 200000, 3));
        garaje.ingresarVehiculo(new CasaRodante("Mercedes", 60000, true));

        garaje.mostrarInformacionGeneral();
        garaje.mostrarVehiculos();
    }
}
