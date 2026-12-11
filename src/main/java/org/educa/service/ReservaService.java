package org.educa.service;

import org.educa.dao.ReservaDAO;
import org.educa.dao.ReservaDAOImpl;
import org.educa.entity.EstadoReserva;
import org.educa.entity.PasajeroEntity;
import org.educa.entity.ReservaEntity;
import org.educa.util.ReservaUtils;

import java.time.LocalDateTime;

public class ReservaService {


    private final ReservaDAO reservaDAO = new ReservaDAOImpl();

    /**
     * Metodo que llama al metodo de {@link ReservaDAOImpl} para persistir la reserva creada junto a sus pasajeros
     * y billetes
     *
     * @param reserva objeto que se va a guardar en la base de datos
     */
    public void save(ReservaEntity reserva) {

        String codigo;
        do {
            codigo = ReservaUtils.generarCodigoReserva();
        } while (reservaDAO.existsByCodigo(codigo));

        reserva.setCodReserva(codigo);
        reserva.setFecReserva(LocalDateTime.now());
        reserva.setEstado(EstadoReserva.CONFIRMADA);

        for (PasajeroEntity pasajero : reserva.getPasajeros()) {
            pasajero.setReserva(reserva);
        }

        reservaDAO.save(reserva);
    }
}
