package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ClienteEntity;
import org.educa.entity.ReservaEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class ClienteDAOImpl implements ClienteDAO {


    /**
     * Metodo que busca un cliente por dni en la base de datos
     *
     * @param dni filtro necesario para buscar el cliente
     * @return ClienteEntity con las reservas y lo pasajeros
     */
    @Override
    public ClienteEntity findByDni(String dni) {

        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {

            session.beginTransaction();

            String hql = "FROM ClienteEntity c WHERE c.dni = :dni";

            Query<ClienteEntity> query = session.createQuery(hql, ClienteEntity.class)
                    .setParameter("dni", dni).setReadOnly(true);
            // el setReadOnly es util solo si sabes que vas a leer el cliente y no cambiarlo durante esa sesión.

            // Ejecuta la consulta y devuelve el cliente encontrado; si no existe, devuelve null.
            // Si encuentra más de un cliente con ese DNI, se produce una excepción.
            ClienteEntity cliente = query.uniqueResult();


            if (cliente != null) {
                Hibernate.initialize(cliente.getReservas());

                for (ReservaEntity reserva : cliente.getReservas()) {
                    Hibernate.initialize(reserva.getPasajeros());
                }
            }


            return cliente;

        }

    }

    /**
     * Inserta la reserva junto con sus pasajeros y billetes. Si falla alguna inserción, no se guarda nada.
     *
     * @param cliente representa el cliente con todos sus datos que se va a persistir en la base de datos
     */
    @Override
    public void saveCliente(ClienteEntity cliente) {

        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {

            session.beginTransaction();

            try {
                session.persist(cliente);
                session.getTransaction().commit();

            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }



        }


    }
}
