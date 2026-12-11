package cl.duoc.estacionamientocentral.model;

import java.util.ArrayList;

public class Propietario {
    private String rut;
    private String nombreCompleto;
    private String telefono;
    private ArrayList<Vehiculo> vehiculos;

    public Propietario() {
        this.vehiculos = new ArrayList<>();
    }

    public Propietario(String rut, String nombreCompleto, String telefono) {
        this.rut = rut;
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
        this.vehiculos = new ArrayList<>();
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public ArrayList<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public void setVehiculos(ArrayList<Vehiculo> vehiculos) {
        this.vehiculos = vehiculos;
    }

    @Override
    public String toString() {
        return "Propietario{" +
                "rut='" + rut + '\'' +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }

}