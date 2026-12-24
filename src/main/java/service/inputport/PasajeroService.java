package service.inputport;

import domain.Pasajero;

import java.util.List;
import java.util.Optional;

public interface PasajeroService {
    //PROPÓSITO DE OPTIONAL: Respresenta que un resutado pueda existir o no.
    //1. EN REGISTRAR: podemos devolver Optional.empty() si el ID ya está registrado.
    //2. EN EL RESTO MENOS LISTAR Y ELIMINAR: podemos devolver Optional.empty() si el pasajero no existe o no se encuentra el id.

    Optional<Pasajero> registrarPasajero(Pasajero pasajero);
    Optional<Pasajero> actualizarPasajero(Pasajero pasajero);
    List<Pasajero> listarPasajeros();
    Optional<Pasajero> buscarPasajeroPorId(int id);
    boolean eliminarPasajeroPorId(int id);
}
