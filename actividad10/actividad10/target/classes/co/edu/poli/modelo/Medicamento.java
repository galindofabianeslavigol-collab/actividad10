package co.edu.poli.actividad10.modelo;

import java.io.Serializable;

public class Medicamento implements Serializable {
    private double peso;
    private String serial;
    private boolean esVencido;
    private double medida;
    private String estado;
    private String etiqueta;

    public Medicamento(double peso, String serial, boolean esVencido, double medida, String estado, String etiqueta) {
        this.peso = peso;
        this.serial = serial;
        this.esVencido = esVencido;
        this.medida = medida;
        this.estado = estado;
        this.etiqueta = etiqueta;
    }

    public double obtenerDosis(double pesoPaciente) {
        return pesoPaciente * 0.1; // ejemplo
    }

    public String descripcionAplicacion() {
        return "Medicamento: " + serial + ", Estado: " + estado;
    }

    // Getters y setters
    public double getPeso() { return peso; }
    public String getSerial() { return serial; }
    public boolean isEsVencido() { return esVencido; }
    public double getMedida() { return medida; }
    public String getEstado() { return estado; }
    public String getEtiqueta() { return etiqueta; }
    public void setEstado(String estado) { this.estado = estado; }
    public void setEtiqueta(String etiqueta) { this.etiqueta = etiqueta; }

    @Override
    public String toString() {
        return descripcionAplicacion();
    }
}
