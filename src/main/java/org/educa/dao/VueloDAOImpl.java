package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.EstadoVuelo;
import org.educa.entity.VueloEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class VueloDAOImpl implements VueloDAO {

    /**
     * Metodo que obtiene vuelos de a base de datos
     *
     * @param origen necesario para obtener unicamente los vuelos que salen del origen especificado
     * @return List<VueloEntity> con los vuelos obtenidos
     */
    @Override
    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {

        try (Session session = HibernateConfiguration.getSessionFactory().openSession()) {

            session.beginTransaction();

            String hql = "FROM VueloEntity WHERE origen = :origen AND estado != :cancelado ORDER BY fecSalida";

            Query<VueloEntity> query = session.createQuery(hql, VueloEntity.class)
                    .setParameter("origen", origen)
                    .setParameter("cancelado", EstadoVuelo.CANCELADO)
                    .setReadOnly(true);


            List<VueloEntity> listaVuelos = query.list();

            for (VueloEntity vuelo : listaVuelos) {
                Hibernate.initialize(vuelo.getDestino());
                Hibernate.initialize(vuelo.getTripulacion());
                Hibernate.initialize(vuelo.getOrigen());
                Hibernate.initialize(vuelo.getAvion());
            }

            return listaVuelos;

        }

    }
}
