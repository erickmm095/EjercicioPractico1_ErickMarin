package com.gimnasio.gimnasiofitness.service.impl;

import com.gimnasio.gimnasiofitness.domain.Reserva;
import com.gimnasio.gimnasiofitness.repository.ReservaRepository;
import com.gimnasio.gimnasiofitness.service.ReservaService;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ReservaServiceImpl implements ReservaService {

    private final ReservaRepository reservaRepository;

    public ReservaServiceImpl(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    @Override
    public List<Reserva> listarReservas() {
        return reservaRepository.findAll();
    }

    @Override
    public void guardar(Reserva reserva) {
        reservaRepository.save(reserva);
    }

    @Override
    public void eliminar(Reserva reserva) {
        reservaRepository.delete(reserva);
    }

    @Override
    public Reserva buscarPorId(Integer id) {
        return reservaRepository.findById(id).orElse(null);
    }
}