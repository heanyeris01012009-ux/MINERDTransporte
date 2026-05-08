package com.minerd.transporte.controller;

import com.minerd.transporte.service.EstudianteService;
import com.minerd.transporte.service.RutaService;
import com.minerd.transporte.service.VehiculoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/publico")
public class PublicoController {

    @Autowired private RutaService rutaService;
    @Autowired private VehiculoService vehiculoService;
    @Autowired private EstudianteService estudianteService;

    @GetMapping("/inicio")
    public String inicio(Model model) {
        model.addAttribute("totalRutas",       rutaService.contarActivas());
        model.addAttribute("totalVehiculos",   vehiculoService.contarActivos());
        model.addAttribute("totalEstudiantes", estudianteService.contarActivos());
        return "publico/inicio";
    }

    @GetMapping("/rutas")
    public String rutas(Model model) {
        model.addAttribute("rutas", rutaService.listarTodas());
        return "publico/rutas";
    }

    @GetMapping("/vehiculos")
    public String vehiculos(Model model) {
        model.addAttribute("vehiculos", vehiculoService.listarTodos());
        return "publico/vehiculos";
    }

    @GetMapping("/registro")
    public String registroForm(Model model) {
        model.addAttribute("rutas", rutaService.listarTodas());
        return "publico/registro";
    }

    @PostMapping("/registro")
    public String registroGuardar(@RequestParam String nombre,
                                   @RequestParam String cedula,
                                   @RequestParam(required = false) String telefono,
                                   @RequestParam(required = false) String email,
                                   RedirectAttributes flash) {
        flash.addFlashAttribute("msgExito",
                "¡Registro exitoso! Bienvenido " + nombre + ". Te notificaremos sobre el transporte.");
        return "redirect:/publico/registro";
    }
}

