package com.gimnasio.gimnasiofitness.controller;

import com.gimnasio.gimnasiofitness.domain.Categoria;
import com.gimnasio.gimnasiofitness.service.CategoriaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**

 *

 * @author Erick MM

 */
@Controller
@RequestMapping("/categoria")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("categorias", categoriaService.listarCategorias());
        return "categoria/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Categoria categoria) {
        return "categoria/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(Categoria categoria) {
        categoriaService.guardar(categoria);
        return "redirect:/categoria/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Categoria categoria, Model model) {
        categoria = categoriaService.buscarPorId(categoria.getId());
        model.addAttribute("categoria", categoria);
        return "categoria/modifica";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Categoria categoria) {
        categoriaService.eliminar(categoria);
        return "redirect:/categoria/listado";
    }
}