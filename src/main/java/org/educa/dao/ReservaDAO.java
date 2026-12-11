package org.educa.dao;

import org.educa.entity.ReservaEntity;

public interface ReservaDAO {

    /**
     * Metodo que persiste la reserva en la base de datos junto a los pasajeros y billetes
     *
     * @param reserva el objeto reserva que se va a guardar
     */
    void save(ReservaEntity reserva);


    /**
     * Metodo que comprueba si ya existe una reserva con el código indicado.
     *
     * @param codigo código de reserva a buscar
     * @return {@code true} si alguna reserva ya usa ese código, {@code false} si está libre
     */
    boolean existsByCodigo(String codigo);
}
