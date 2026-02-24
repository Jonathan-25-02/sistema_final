package com.utc.PFinalAE.controller;

// --- ESTOS IMPORTS FALTABAN ---
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
// ------------------------------

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.utc.PFinalAE.service.ActividadesEspecificasCargoService;
import com.utc.PFinalAE.service.CargoService;
import com.utc.PFinalAE.model.ActividadesEspecificasCargo;

@Controller
@RequestMapping("/actividades")
public class ActividadesEspecificasCargoController {

    private final ActividadesEspecificasCargoService service;
    private final CargoService cargoService;

    public ActividadesEspecificasCargoController(ActividadesEspecificasCargoService service, CargoService cargoService) {
        this.service = service;
        this.cargoService = cargoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("actividades", service.listar());
        return "actividades/lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("actividad", new ActividadesEspecificasCargo());
        model.addAttribute("cargos", cargoService.listar());
        return "actividades/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("actividad") ActividadesEspecificasCargo actividad, 
                          BindingResult result, 
                          org.springframework.web.servlet.mvc.support.RedirectAttributes flash,
                          Model model) {
        
        if (result.hasErrors()) {
            model.addAttribute("cargos", cargoService.listar()); 
            return "actividades/form";
        }
        service.guardar(actividad);
        flash.addFlashAttribute("success", "¡Actividad registrada correctamente!");
        return "redirect:/actividades";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("actividad", service.obtenerPorId(id));
        model.addAttribute("cargos", cargoService.listar());
        return "actividades/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, org.springframework.web.servlet.mvc.support.RedirectAttributes flash) {
        service.eliminar(id);
        flash.addFlashAttribute("info", "Actividad removida del sistema.");
        return "redirect:/actividades";
    }
}
