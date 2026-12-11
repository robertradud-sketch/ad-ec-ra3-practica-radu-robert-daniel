package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ReservaEntity;
import org.hibernate.Session;

public class ReservaDAOImpl implements ReservaDAO {

    /**
     * Metodo que persiste la reserva en la base de datos junto a sus pasajeros y billetes que se guardan en cascada
     * en una unica transaccion
     *
     * @param reserva el objeto que se va a guardar en la base de datos que a su vez contiene pasajeros y billetes
     */
    @Override
    public void save(ReservaEntity reserva) {

        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {

            session.beginTransaction();
            try {
                session.persist(reserva);
                session.getTransaction().commit();

            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }

        }
    }

    /**
     * Comprueba si ya existe una reserva con el código indicado.
     *
     * @param codigo código de reserva a buscar
     * @return {@code true} si alguna reserva ya usa ese código, {@code false} si está libre
     */
    @Override
    public boolean existsByCodigo(String codigo) {
        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {
            String hql = "SELECT COUNT(r) FROM ReservaEntity r WHERE r.codReserva = :codigo";

            return session.createQuery(hql, Long.class)
                    .setParameter("codigo", codigo)
                    .uniqueResult() > 0;
        }
    }
}
