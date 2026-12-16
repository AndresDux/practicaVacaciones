package domain;

import java.time.LocalDateTime;

public class Viaje {
    private int id;
    private String destino;
    private LocalDateTime fechaSalida;
    private double precio;
    private Piloto piloto;

    public Viaje(int id, String destino, LocalDateTime fechaSalida, double precio, Piloto piloto) {
        this.id = id;
        this.destino = destino;
        this.fechaSalida = fechaSalida;
        this.precio = precio;
        this.piloto = piloto;
    }

    //GETTERS:
    public int getId() {
        return id;
    }

    public String getDestino() {
        return destino;
    }

    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }

    public double getPrecio() {
        return precio;
    }

    public Piloto getPiloto() {
        return piloto;
    }


    //SETTERS:
    public void setId(int id) {
        this.id = id;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setFechaSalida(LocalDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setPiloto(Piloto piloto) {
        this.piloto = piloto;
    }
}
