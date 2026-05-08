package com.minerd.transporte.controller;

import com.minerd.transporte.service.EstudianteService;
import com.minerd.transporte.service.RutaService;
import com.minerd.transporte.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private RutaService rutaService;

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute("activePage", "dashboard");
        model.addAttribute("totalEstudiantes", estudianteService.contarActivos());
        model.addAttribute("totalRutas", rutaService.contarActivas());
        model.addAttribute("totalVehiculos", vehiculoService.contarActivos());
        model.addAttribute("totalRegistros", estudianteService.contarTotal());
        model.addAttribute("rutas", rutaService.listarTodas());

        model.addAttribute("ultimosEstudiantes",
                estudianteService.listarTodos().stream()
                        .sorted((a, b) -> Long.compare(b.getId(), a.getId()))
                        .limit(5)
                        .toList()
        );

        return "dashboard";
    }
}