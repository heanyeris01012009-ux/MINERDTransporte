package com.minerd.transporte.controller;

import com.minerd.transporte.model.Vehiculo;
import com.minerd.transporte.service.RutaService;
import com.minerd.transporte.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/vehiculos")
public class VehiculoController {

    @Autowired private VehiculoService vehiculoService;
    @Autowired private RutaService rutaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("activePage", "vehiculos");
        model.addAttribute("vehiculos", vehiculoService.listarTodos());
        return "vehiculos/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("activePage", "vehiculos");
        model.addAttribute("vehiculo", new Vehiculo());
        model.addAttribute("rutas", rutaService.listarTodas());
        model.addAttribute("accion", "Nuevo");
        return "vehiculos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Vehiculo vehiculo,
                          BindingResult result, Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("rutas", rutaService.listarTodas());
            model.addAttribute("accion", vehiculo.getId() == null ? "Nuevo" : "Editar");
            return "vehiculos/formulario";
        }
        vehiculoService.guardar(vehiculo);
        flash.addFlashAttribute("msgExito", "Vehículo guardado correctamente.");
        return "redirect:/vehiculos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("activePage", "vehiculos");
        model.addAttribute("vehiculo", vehiculoService.obtenerPorId(id));
        model.addAttribute("rutas", rutaService.listarTodas());
        model.addAttribute("accion", "Editar");
        return "vehiculos/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        vehiculoService.eliminar(id);
        flash.addFlashAttribute("msgExito", "Vehículo eliminado.");
        return "redirect:/vehiculos";
    }
}