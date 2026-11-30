package com.freud.crud.controller;


import com.freud.crud.model.Tarea;
import com.freud.crud.service.TareaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tareas")
public class TareaController {

    private final TareaService service;

    public TareaController(TareaService service) {
        this.service = service;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("tareas", service.listar());
        return "tareas";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("tarea", new Tarea());
        return "formulario";
    }

    @PostMapping
    public String crear(@ModelAttribute Tarea tarea) {
        service.crear(tarea);
        return "redirect:/tareas";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("tarea", service.obtener(id)
                .orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada: " + id)));
        return "formulario";
    }

    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id, @ModelAttribute Tarea tarea) {
        service.actualizar(id, tarea);
        return "redirect:/tareas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return "redirect:/tareas";
    }
}