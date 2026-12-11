package org.educa.dao;

import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;

import java.util.List;


public interface AsientoDAO {

    /**
     * Metodo que obtiene asientos disponibles
     *
     * @param vuelo necesario para filtrar la busqueda para un determinado vuelo
     * @return List<AsientoEntity> con todos los vuelos encontrados
     */
    List<AsientoEntity> findDisponibles(VueloEntity vuelo);
}
