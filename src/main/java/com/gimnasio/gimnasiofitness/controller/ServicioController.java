package com.gimnasio.gimnasiofitness.controller;

import com.gimnasio.gimnasiofitness.domain.Servicio;
import com.gimnasio.gimnasiofitness.service.CategoriaService;
import com.gimnasio.gimnasiofitness.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**

 *

 * @author Erick MM

 */
@Controller
@RequestMapping("/servicio")
public class ServicioController {

    private final ServicioService servicioService;
    private final CategoriaService categoriaService;

    public ServicioController(ServicioService servicioService, CategoriaService categoriaService) {
        this.servicioService = servicioService;
        this.categoriaService = categoriaService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("servicios", servicioService.listarServicios());
        return "servicio/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Servicio servicio, Model model) {
        model.addAttribute("categorias", categoriaService.listarCategorias());
        return "servicio/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(Servicio servicio) {
        servicioService.guardar(servicio);
        return "redirect:/servicio/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Servicio servicio, Model model) {
        servicio = servicioService.buscarPorId(servicio.getId());
        model.addAttribute("servicio", servicio);
        model.addAttribute("categorias", categoriaService.listarCategorias());
        return "servicio/modifica";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Servicio servicio) {
        servicioService.eliminar(servicio);
        return "redirect:/servicio/listado";
    }
}