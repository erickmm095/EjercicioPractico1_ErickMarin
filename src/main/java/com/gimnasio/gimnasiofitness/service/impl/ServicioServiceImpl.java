package com.gimnasio.gimnasiofitness.service.impl;

import com.gimnasio.gimnasiofitness.domain.Servicio;
import com.gimnasio.gimnasiofitness.repository.ServicioRepository;
import com.gimnasio.gimnasiofitness.service.ServicioService;
import java.util.List;
import org.springframework.stereotype.Service;

/**

 *

 * @author Erick MM

 */
@Service
public class ServicioServiceImpl implements ServicioService {

    private final ServicioRepository servicioRepository;

    public ServicioServiceImpl(ServicioRepository servicioRepository) {
        this.servicioRepository = servicioRepository;
    }

    @Override
    public List<Servicio> listarServicios() {
        return servicioRepository.findAll();
    }

    @Override
    public void guardar(Servicio servicio) {
        servicioRepository.save(servicio);
    }

    @Override
    public void eliminar(Servicio servicio) {
        servicioRepository.delete(servicio);
    }

    @Override
    public Servicio buscarPorId(Integer id) {
        return servicioRepository.findById(id).orElse(null);
    }
}