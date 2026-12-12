package cl.duoc.estacionamientocentral.model;
import java.time.LocalDate;

public class Auto extends Vehiculo{
    private int puertas;
    private String tamano;

    public Auto() {
    }

    public Auto(int idVehiculo, String patente, String marca, String modelo, String color, int anioFabricacion, LocalDate fechaIngreso, boolean dejaLlaves, String estado, Propietario propietario, int puertas, String tamano) {
        super(idVehiculo, patente, marca, modelo, color, anioFabricacion, fechaIngreso, dejaLlaves, estado, propietario);
        this.puertas = puertas;
        this.tamano = tamano;
    }

    public int getPuertas() {
        return puertas;
    }

    public void setPuertas(int puertas) {
        this.puertas = puertas;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    @Override
    public String toString() {
        return super.toString() + "Auto{" +
                "puertas=" + puertas +
                ", tamano='" + tamano + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "AUTO";
    }

    // Auto: $2.000
    @Override
    public double calcularCostoBase() {
        return 2000;
    }

    // Más $500 si es SUV
    @Override
    public double calcularRecargo() {
        if("SUV".equalsIgnoreCase(tamano)){
            return 500;
        }
        return 0;
    }

    @Override
    public double calcularTarifa() {
        return calcularCostoBase() + calcularRecargo();
    }

    @Override
    public String mostrarResumen() {
        return super.mostrarResumen() +
                "\nPuertas: " + puertas +
                "\nTamaño: " + tamano;
    }

}
