package org.educa.service;

import org.educa.dao.VueloDAO;
import org.educa.dao.VueloDAOImpl;
import org.educa.entity.AeropuertoEntity;
import org.educa.entity.VueloEntity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;

public class VueloService {


    private final VueloDAO vueloDAO = new VueloDAOImpl();


    /**
     * Metodo que llama al metodo de la clase {@link VueloDAOImpl} para obtener vuelos
     *
     * @param origen necesario para filtrar solo los vuelos que salen del origen pasado por parametro
     * @return List<VueloEntity> con los vuelos obtenidos
     */
    public List<VueloEntity> findByOrigen(AeropuertoEntity origen) {

        return vueloDAO.findByOrigen(origen);

    }

    /**
     * Metodo que calcula el precio base de un vuelo
     *
     * @param vuelo sobre el que se va a calcular el precio base
     * @return BigDecimal que representa el precio base del vuelo pasado por parametro
     */

    public BigDecimal getPrecioBase(VueloEntity vuelo) {
        Duration duration = Duration.between(vuelo.getFecSalida(), vuelo.getFecLlegada());

        double precioBase = duration.toMinutes() * 0.75;

        return BigDecimal.valueOf(precioBase).setScale(2, RoundingMode.HALF_UP);
    }
}
