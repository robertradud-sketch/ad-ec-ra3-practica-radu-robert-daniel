package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class AeropuertoDAOImpl implements AeropuertoDAO {

    /**
     * Metodo que obtiene todos los aeropuertos disponibles en la base de datos
     * @return List<AeropuertoEntity> con todos los aeropuertos existentes
     */
    @Override
    public List<AeropuertoEntity> findAll() {


        try(Session session = HibernateConfiguration.getSessionFactory().openSession()) {

            session.beginTransaction();

            String hql = "FROM AeropuertoEntity";

            Query<AeropuertoEntity> query = session.createQuery(hql, AeropuertoEntity.class)
                    .setReadOnly(true);


            return query.list();
        }



    }
}
