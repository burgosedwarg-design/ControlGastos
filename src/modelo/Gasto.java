package modelo;

import java.util.Date;

public class Gasto {
    private int id;
    private String descripcion;
    private double valor;
    private Date fecha;

    // Constructor
    public Gasto(String descripcion, double valor, Date fecha) {
        this.descripcion = descripcion;
        this.valor = valor;
        this.fecha = fecha;
    }

    // Getters y setters

    public String getDescripcion() {
        return descripcion;
    }

    public double getValor() {
        return valor;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
}