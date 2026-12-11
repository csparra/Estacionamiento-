package cl.duoc.estacionamientocentral.model;

import java.time.LocalDate;

public class Moto extends Vehiculo{
    private int cilindrada;
    private String tipoMoto;

    public Moto() {
    }

    public Moto(int idVehiculo, String patente, String marca, String modelo, String color, int anioFabricacion, LocalDate fechaIngreso, boolean dejaLlaves, String estado, Propietario propietario, int cilindrada, String tipoMoto) {
        super(idVehiculo, patente, marca, modelo, color, anioFabricacion, fechaIngreso, dejaLlaves, estado, propietario);
        this.cilindrada = cilindrada;
        this.tipoMoto = tipoMoto;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getTipoMoto() {
        return tipoMoto;
    }

    public void setTipoMoto(String tipoMoto) {
        this.tipoMoto = tipoMoto;
    }

    @Override
    public String toString() {
        return super.toString() + "Moto{" +
                "cilindrada=" + cilindrada +
                ", tipoMoto='" + tipoMoto + '\'' +
                '}';
    }

    @Override
    public String getTipo() {
        return "MOTO";
    }


    @Override
    public double calcularCostoBase() {
        return 1000;
    }

    @Override
    public double calcularRecargo() {
        if(cilindrada > 250){
            return 300;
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
                "\nCilindrada: " + cilindrada + " cc" +
                "\nTipo de moto: " + tipoMoto;
    }

}