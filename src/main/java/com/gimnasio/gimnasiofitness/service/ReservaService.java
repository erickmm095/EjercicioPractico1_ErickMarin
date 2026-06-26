package com.gimnasio.gimnasiofitness.service;

import com.gimnasio.gimnasiofitness.domain.Reserva;
import java.util.List;

/**

 *

 * @author Erick MM

 */
public interface ReservaService {

    public List<Reserva> listarReservas();

    public void guardar(Reserva reserva);

    public void eliminar(Reserva reserva);

    public Reserva buscarPorId(Integer id);

}