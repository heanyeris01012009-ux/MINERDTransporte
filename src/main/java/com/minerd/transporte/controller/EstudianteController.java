package com.minerd.transporte.controller;

import com.minerd.transporte.model.Estudiante;
import com.minerd.transporte.service.EstudianteService;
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
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired private EstudianteService estudianteService;
    @Autowired private RutaService rutaService;

    @GetMapping
    public String listar(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("activePage", "estudiantes");
        model.addAttribute("estudiantes", estudianteService.buscar(q));
        model.addAttribute("q", q);
        return "estudiantes/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("activePage", "estudiantes");
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("rutas", rutaService.listarTodas());
        model.addAttribute("accion", "Nuevo");
        return "estudiantes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Estudiante estudiante,
                          BindingResult result,
                          @RequestParam(required = false) Long rutaId,
                          Model model,
                          RedirectAttributes flash) {
        try {
            if (result.hasErrors()) {
                model.addAttribute("rutas", rutaService.listarTodas());
                model.addAttribute("accion", "Guardar");
                return "estudiantes/formulario";
            }
            if (rutaId != null) {
                estudiante.setRuta(rutaService.obtenerPorId(rutaId));
            } else {
                estudiante.setRuta(null);
            }
            estudianteService.guardar(estudiante);
            flash.addFlashAttribute("msgExito", "Estudiante guardado correctamente.");
            return "redirect:/estudiantes";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("rutas", rutaService.listarTodas());
            model.addAttribute("accion", "Guardar");
            return "estudiantes/formulario";
        }
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("activePage", "estudiantes");
        model.addAttribute("estudiante", estudianteService.obtenerPorId(id));
        model.addAttribute("rutas", rutaService.listarTodas());
        model.addAttribute("accion", "Editar");
        return "estudiantes/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        estudianteService.eliminar(id);
        flash.addFlashAttribute("msgExito", "Estudiante eliminado.");
        return "redirect:/estudiantes";
    }
}