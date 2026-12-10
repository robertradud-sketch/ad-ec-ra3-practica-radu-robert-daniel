package org.educa.service;

import org.educa.dao.ReservaDAO;
import org.educa.dao.ReservaDAOImpl;
import org.educa.entity.ReservaEntity;
import org.educa.util.ReservaUtils;

public class ReservaService {


    private final ReservaDAO reservaDAO = new ReservaDAOImpl();

    public void save(ReservaEntity reserva) {

        reserva.setCodReserva(ReservaUtils.generarCodigoReserva());
        reservaDAO.save(reserva);
    }
}
