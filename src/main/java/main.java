import domain.Pasajero;
import domain.Piloto;
import domain.Reserva;
import domain.Viaje;
import domain.enums.TipoPasajero;

import java.time.LocalDateTime;

public class main {
    public static void main(String[] args) {
        Pasajero pasajero1 = new Pasajero(1, "Rick", 0, TipoPasajero.VIP);

//        System.out.println(pasajero1.getNombre());
//        System.out.println(pasajero1.getId());
//        System.out.println(pasajero1.getEdad());
//        System.out.println(pasajero1.getTipoPasajero());

        Piloto piloto1 = new Piloto(45, "Ferdinand", 48, 12);

        LocalDateTime fecha1 = LocalDateTime.of(2077, 4, 14, 7, 22);
        Viaje viaje1 = new Viaje(20, "Luna", fecha1, 5000, piloto1);

        Reserva reserva1 = new Reserva(5, pasajero1, viaje1);

        System.out.println(reserva1.getPasajero());
    }
}
