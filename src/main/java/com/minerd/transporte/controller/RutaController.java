package com.minerd.transporte.controller;

import com.minerd.transporte.model.Ruta;
import com.minerd.transporte.service.RutaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rutas")
public class RutaController {

    @Autowired private RutaService rutaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("activePage", "rutas");
        model.addAttribute("rutas", rutaService.listarTodas());
        return "rutas/lista";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("activePage", "rutas");
        model.addAttribute("ruta", new Ruta());
        model.addAttribute("accion", "Nueva");
        return "rutas/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Ruta ruta,
                          BindingResult result, Model model,
                          RedirectAttributes flash) {
        if (result.hasErrors()) {
            model.addAttribute("accion", ruta.getId() == null ? "Nueva" : "Editar");
            return "rutas/formulario";
        }
        rutaService.guardar(ruta);
        flash.addFlashAttribute("msgExito", "Ruta guardada correctamente.");
        return "redirect:/rutas";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("activePage", "rutas");
        model.addAttribute("ruta", rutaService.obtenerPorId(id));
        model.addAttribute("accion", "Editar");
        return "rutas/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        rutaService.eliminar(id);
        flash.addFlashAttribute("msgExito", "Ruta eliminada.");
        return "redirect:/rutas";
    }
}