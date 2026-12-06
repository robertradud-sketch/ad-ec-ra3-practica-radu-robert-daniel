package org.educa.service;

import org.educa.dao.ClienteDAO;
import org.educa.dao.ClienteDAOImpl;
import org.educa.entity.ClienteEntity;

public class ClienteService {


    private final ClienteDAO clienteDAO = new ClienteDAOImpl();

    /**
     * Metodo que llama al metodo de la clase {@link ClienteDAOImpl} que obtiene el cliente con el dni especificado
     *
     * @param dni que recibe el metodo , necesario para saber los datos del cliente a devolver
     * @return ClienteEntity con sus reservas y pasajeros
     */
    public ClienteEntity findByDNI(String dni) {

        return clienteDAO.findByDni(dni);
    }


    /**
     * Metodo que llama a otro metodo de la clase {@link ClienteDAOImpl} que guarda un cliente en la base de datos
     *
     * @param cliente objeto Cliente que se crea en el main y se pasa por parametro para posteriormente persistirlo en
     *                la base de datos
     */
    public void saveCliente(ClienteEntity cliente) {

        clienteDAO.saveCliente(cliente);
    }
}
