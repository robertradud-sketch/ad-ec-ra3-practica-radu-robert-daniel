package org.educa.service;

import org.educa.entity.BilleteEntity;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;

public class BilleteService {


    private final VueloService vueloService = new VueloService();


    /**
     * Calcula el precio final del billete aplicando el suplemento del asiento y los descuentos correspondientes.
     * @param billete billete al que se le calcula el precio
     * @param numReservas numero de reservas previas del cliente
     */
    public void calculatePrecio(BilleteEntity billete, int numReservas) {
        BigDecimal precioBaseVuelo = vueloService.getPrecioBase(billete.getVuelo());
        BigDecimal precioBillete = precioBaseVuelo.add(billete.getAsiento().getSuplemento());

        long anos = ChronoUnit.YEARS.between(billete.getPasajero().getFecNac(), billete.getVuelo().getFecSalida()
                .toLocalDate());

        if (anos < 12) {
            precioBillete = precioBillete.subtract(precioBillete.multiply(BigDecimal.valueOf(0.2)));
        }
        if (numReservas > 3) {
            precioBillete = precioBillete.subtract(precioBillete.multiply(BigDecimal.valueOf(0.1)));
        }

        billete.setPrecio(precioBillete.setScale(2, RoundingMode.HALF_UP));
    }
}
