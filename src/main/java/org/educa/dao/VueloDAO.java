package org.educa.dao;

import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

import java.util.List;

public interface VueloDAO {

    /**
     * Metodo que obtiene vuelos de la base de datos
     *
     * @param origen necesario para devolver unicamente los aeropuertos que salen del origen especificado por parametro
     * @return List<VueloEntity> con todos los vuelos obtenidos
     */
    List<VueloEntity> findByOrigen(AeropuertoEntity origen);
}
