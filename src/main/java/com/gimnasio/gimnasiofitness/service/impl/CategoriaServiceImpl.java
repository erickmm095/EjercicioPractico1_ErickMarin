package com.gimnasio.gimnasiofitness.service.impl;

import com.gimnasio.gimnasiofitness.domain.Categoria;
import com.gimnasio.gimnasiofitness.repository.CategoriaRepository;
import com.gimnasio.gimnasiofitness.service.CategoriaService;
import java.util.List;
import org.springframework.stereotype.Service;

/**

 *

 * @author Erick MM

 */
@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaServiceImpl(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Override
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @Override
    public void guardar(Categoria categoria) {
        categoriaRepository.save(categoria);
    }

    @Override
    public void eliminar(Categoria categoria) {
        categoriaRepository.delete(categoria);
    }

    @Override
    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id).orElse(null);
    }
}