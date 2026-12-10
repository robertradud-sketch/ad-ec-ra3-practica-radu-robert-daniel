package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ReservaEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;

public class ReservaDAOImpl implements ReservaDAO {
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
