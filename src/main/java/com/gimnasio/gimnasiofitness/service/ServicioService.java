package com.gimnasio.gimnasiofitness.service;

import com.gimnasio.gimnasiofitness.domain.Servicio;
import java.util.List;

/**

 *

 * @author Erick MM

 */
public interface ServicioService {

    public List<Servicio> listarServicios();

    public void guardar(Servicio servicio);

    public void eliminar(Servicio servicio);

    public Servicio buscarPorId(Integer id);

}