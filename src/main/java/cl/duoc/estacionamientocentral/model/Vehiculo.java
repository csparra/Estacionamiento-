package cl.duoc.estacionamientocentral.model;
import java.time.LocalDate;

public abstract class Vehiculo implements IResumenVehiculo{
    protected int idVehiculo;
    protected String patente;
    protected String marca;
    protected String modelo;
    protected String color;
    protected int anioFabricacion;
    protected LocalDate fechaIngreso;
    protected boolean dejaLlaves;
    protected double tarifa;
    protected String estado;
    protected Propietario propietario;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, String patente, String marca, String modelo, String color, int anioFabricacion, LocalDate fechaIngreso, boolean dejaLlaves, String estado, Propietario propietario) {
        this.idVehiculo = idVehiculo;
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.anioFabricacion = anioFabricacion;
        this.fechaIngreso = fechaIngreso;
        this.dejaLlaves = dejaLlaves;
        this.estado = estado;
        this.propietario = propietario;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public boolean isDejaLlaves() {
        return dejaLlaves;
    }

    public void setDejaLlaves(boolean dejaLlaves) {
        this.dejaLlaves = dejaLlaves;
    }

    // La tarifa no se ingresa: se calcula según el tipo de vehículo
    public double getTarifa() {
        this.tarifa = calcularTarifa();
        return tarifa;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        this.propietario = propietario;
    }

    public String getNombrePropietario() {
        return propietario.getNombreCompleto();
    }


    @Override
    public String toString() {
        return "Vehiculo{" +
                "idVehiculo=" + idVehiculo +
                ", patente='" + patente + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", color='" + color + '\'' +
                ", anioFabricacion=" + anioFabricacion +
                ", fechaIngreso=" + fechaIngreso +
                ", dejaLlaves=" + dejaLlaves +
                ", tarifa=" + tarifa +
                ", estado='" + estado + '\'' +
                ", propietario=" + propietario +
                '}';
    }


    @Override
    public String mostrarResumen() {
        return "Patente: " + patente +
                "\nVehículo: " + marca + " " + modelo + " " + color + " (" + anioFabricacion + ")" +
                "\nPropietario: " + propietario.getNombreCompleto() + " (" + propietario.getRut() + ")" +
                "\nTeléfono: " + propietario.getTelefono() +
                "\nIngreso: " + fechaIngreso +
                "\nDeja llaves: " + (dejaLlaves ? "Sí" : "No") +
                "\nEstado: " + estado +
                "\nTarifa: $" + String.format("%,d", (int) getTarifa()).replace(',', '.');
    }



    public abstract String getTipo();

    public abstract double calcularCostoBase();

    public abstract double calcularRecargo();

    public abstract double calcularTarifa();

}
