package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;

public class VueloDAOImpl implements VueloDAO {
    @Override
    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {

        return null;

    }
}
