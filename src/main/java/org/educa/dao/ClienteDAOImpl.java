package org.educa.dao;

import org.educa.configuration.HibernateConfiguration;
import org.educa.entity.ClienteEntity;
import org.hibernate.Session;

public class ClienteDAOImpl implements ClienteDAO {


    @Override
    public ClienteEntity findByDni(String dni) {

        try(Session session = HibernateConfiguration.getSessionFactory().openSession()) {
            session.beginTransaction();

            try {
                session.get(ClienteEntity.class, dni)
            }
        }

        return null;
    }
}
