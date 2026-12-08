package org.educa.service;

import org.educa.dao.AsientoDAO;
import org.educa.dao.AsientoDAOImpl;
import org.educa.entity.AsientoEntity;
import org.educa.entity.ClaseAsiento;
import org.educa.entity.VueloEntity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

public class AsientoService {

    private final AsientoDAO asientoDAO = new AsientoDAOImpl();


    /**
     * Metodo que llama al metodo de la clase {@link AsientoDAOImpl} para obtener asientos libres
     * @param vuelo necesario para obtener los asientos libres especificos del este vuelo
     * @return List<AsientoEntity> con todos los asientos disponibles encontrados
     */
    public List<AsientoEntity> findDisponibles(VueloEntity vuelo) {

        List<AsientoEntity> listaAsientos = asientoDAO.findDisponibles(vuelo);

        for(AsientoEntity asiento : listaAsientos) {
            calcularSuplemento(asiento);
        }


        return listaAsientos;
    }


    /**
     * Metodo que calcula el suplemento para cada asiento
     * @param asiento necesario para saber sobre que asiento calcular el suplemento
     */
    private void calcularSuplemento(AsientoEntity asiento) {
        BigDecimal suplemento;

        switch (asiento.getClase()) {

            case ClaseAsiento.TURISTA ->
                    suplemento = BigDecimal.valueOf(0).setScale(2, RoundingMode.HALF_UP);

            case ClaseAsiento.PREMIUM_ECONOMY ->
                suplemento = BigDecimal.valueOf(35).setScale(2, RoundingMode.HALF_UP);

            case ClaseAsiento.BUSINESS ->
                    suplemento = BigDecimal.valueOf(120).setScale(2, RoundingMode.HALF_UP);

            default ->
                    suplemento = BigDecimal.valueOf(250).setScale(2, RoundingMode.HALF_UP);

        }

        asiento.setSuplemento(suplemento);

    }


}
