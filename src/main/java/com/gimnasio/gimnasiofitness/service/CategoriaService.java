package com.gimnasio.gimnasiofitness.service;

import com.gimnasio.gimnasiofitness.domain.Categoria;
import java.util.List;

/**

 *

 * @author Erick MM

 */
public interface CategoriaService {

    public List<Categoria> listarCategorias();

    public void guardar(Categoria categoria);

    public void eliminar(Categoria categoria);

    public Categoria buscarPorId(Integer id);

}