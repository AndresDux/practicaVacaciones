package domain;

public class Reserva {
    private int id;
    private Pasajero pasajero;
    private Viaje viaje;

    public Reserva(int id, Pasajero pasajero, Viaje viaje) {
        this.id = id;
        this.pasajero = pasajero;
        this.viaje = viaje;
    }

    //GETTERS:
    public int getId() {
        return id;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public Viaje getViaje() {
        return viaje;
    }


    //SETTERS:
    public void setId(int id) {
        this.id = id;
    }

    public void setPasajero(Pasajero pasajero) {
        this.pasajero = pasajero;
    }

    public void setViaje(Viaje viaje) {
        this.viaje = viaje;
    }
}
