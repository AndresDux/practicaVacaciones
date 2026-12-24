package service.outputport;

import domain.Pasajero;

import java.util.List;
import java.util.Optional;

public interface PasajeroRepository {
    Pasajero guardarPasajero(Pasajero pasajero);
    Optional<Pasajero> actualizarPasajero(Pasajero pasajero);
    List<Pasajero> listarPasajeros();
    Optional<Pasajero> buscarPasajeroPorId(int id);
    boolean eliminarPasajeroPorId(int id);
}