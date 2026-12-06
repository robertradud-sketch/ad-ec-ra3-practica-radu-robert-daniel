package org.educa.dao;

import org.educa.entity.AeropuertoEntity;

import java.util.List;


public interface AeropuertoDAO {

    /**
     * Metodo que busca todos los aeropuertos disponibles
     *
     * @return List<AeropuertoEntity> con todos los aeropuertos obtenido de la base de datos
     */
    List<AeropuertoEntity> findAll();
}
