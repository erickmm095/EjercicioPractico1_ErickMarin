package com.gimnasio.gimnasiofitness.controller;

import com.gimnasio.gimnasiofitness.domain.Reserva;
import com.gimnasio.gimnasiofitness.service.ReservaService;
import com.gimnasio.gimnasiofitness.service.ServicioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/reserva")
public class ReservaController {

    private final ReservaService reservaService;
    private final ServicioService servicioService;

    public ReservaController(ReservaService reservaService, ServicioService servicioService) {
        this.reservaService = reservaService;
        this.servicioService = servicioService;
    }

    @GetMapping("/listado")
    public String listado(Model model) {
        model.addAttribute("reservas", reservaService.listarReservas());
        return "reserva/listado";
    }

    @GetMapping("/nuevo")
    public String nuevo(Reserva reserva, Model model) {
        model.addAttribute("servicios", servicioService.listarServicios());
        return "reserva/modifica";
    }

    @PostMapping("/guardar")
    public String guardar(Reserva reserva) {
        reservaService.guardar(reserva);
        return "redirect:/reserva/listado";
    }

    @GetMapping("/modificar/{id}")
    public String modificar(Reserva reserva, Model model) {
        reserva = reservaService.buscarPorId(reserva.getId());
        model.addAttribute("reserva", reserva);
        model.addAttribute("servicios", servicioService.listarServicios());
        return "reserva/modifica";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(Reserva reserva) {
        reservaService.eliminar(reserva);
        return "redirect:/reserva/listado";
    }
}