package org.educa.dao;

import org.educa.entity.ClienteEntity;

public interface ClienteDAO {

    /**
     * Metodo que enecuentra un cliente por su dni
     *
     * @param dni pasado por el usaurio para encontrar el cliente deseado
     * @return ClienteEntity que ademas contiene sus reservas y pasajeros
     */
    ClienteEntity findByDni(String dni);

    /**
     * Metodo que guarda un cliente en la base de datos
     *
     * @param cliente que representa el objeto cliente que se va a guardar
     */
    void saveCliente(ClienteEntity cliente);
}
