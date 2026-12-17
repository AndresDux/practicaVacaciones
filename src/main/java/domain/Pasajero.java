package domain;

import domain.enums.TipoPasajero;

public class Pasajero extends Persona {
    private TipoPasajero tipoPasajero;


    public Pasajero(int id, String nombre, int edad, TipoPasajero tipoPasajero) {
        super(id, nombre, edad);
        this.tipoPasajero = tipoPasajero;
    }

    //GETTERS:
    public TipoPasajero getTipoPasajero() {
        return tipoPasajero;
    }


    //SETTERS:
    public void setTipoPasajero(TipoPasajero tipoPasajero){
        this.tipoPasajero = tipoPasajero;
    }

    //PARA QUE MUESTRE TODOS LOS DATOS AL LLAMAR A GETPASAJERO. EL PRINT LLAMA AL MÉT.ODO TOSTRING AUTOMÁTICAMENTE.
//    @Override
//    public String toString() {
//        return "ID: " + getId() + "\nNOMBRE: " + getNombre() +
//                "\nEDAD: " + getEdad() + "\nTIPO DE PASAJERO: " + getTipoPasajero();
//    }
}
