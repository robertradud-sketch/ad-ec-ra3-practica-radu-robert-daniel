package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ReservaEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;

public class ReservaDAOImpl implements ReservaDAO {

    /**
     * Metodo que persiste la reserva en la base de datos junto a sus pasajeros y billetes que se guardan en cascada
     * en una unica transaccion
     * @param reserva el objeto que se va a guardar en la base de datos que a su vez contiene pasajeros y billetes
     */
    @Override
    public void save(ReservaEntity reserva) {

        try(Session session = HibernateConfiguration.getSessionFactory().openSession()) {

            session.beginTransaction();
            try {
                session.persist(reserva);

            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }

            session.getTransaction().commit();
        }
    }
}
