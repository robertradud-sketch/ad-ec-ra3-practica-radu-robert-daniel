package org.educa.service;

import org.educa.dao.AeropuertoDAO;
import org.educa.dao.AeropuertoDAOImpl;
import org.educa.entity.AeropuertoEntity;

import java.util.List;

public class AeropuertoService {

    private final AeropuertoDAO aeropuertoDAO = new AeropuertoDAOImpl();


    /**
     * Metodo que llama a la clase {@link AeropuertoDAOImpl} para obtener todos los aeropuertos disponibles
     *
     * @return List<AeropuertoEntity> con todos los aeropuertos existentes en la base de datos
     */
    public List<AeropuertoEntity> findAll() {


        return aeropuertoDAO.findAll();
    }
}
