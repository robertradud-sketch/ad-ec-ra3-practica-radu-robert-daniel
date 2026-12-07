package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AsientoEntity;
import org.educa.entity.VueloEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class AsientoDAOImpl implements AsientoDAO {


    @Override
    public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {

        try(Session session = HibernateConfiguration.getSessionFactory().openSession()) {

            String hql = "FROM AsientoEntity WHERE avion = :avion";

            Query<AsientoEntity> query = session.createQuery(hql, AsientoEntity.class)
                    .setParameter("avion", vuelo.getAvion());

            return query.list();
        }

    }
}
