package com.utc.PFinalAE.controller;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // Importación necesaria

import com.utc.PFinalAE.model.Cargo;
import com.utc.PFinalAE.service.CargoService;

@Controller
@RequestMapping("/cargos")
public class CargoController {

    private final CargoService cargoService;

    public CargoController(CargoService cargoService) {
        this.cargoService = cargoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cargos", cargoService.listar());
        return "cargos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cargo", new Cargo());
        return "cargos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("cargo") Cargo cargo,
                          BindingResult result,
                          RedirectAttributes flash, // Limpiado aquí
                          Model model) {

        if (result.hasErrors()) {
            return "cargos/form";
        }

        cargoService.guardar(cargo);
        flash.addFlashAttribute("success", "¡Cargo guardado con éxito!");
        return "redirect:/cargos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("cargo", cargoService.obtenerPorId(id));
        return "cargos/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        try {
        	cargoService.eliminar(id);
            flash.addFlashAttribute("success", "Cargo eliminado con éxito.");
        } catch (Exception e) {
            // Captura el error de integridad referencial
            flash.addFlashAttribute("error", "No se puede eliminar el cargo: tiene actividades relacionadas. Elimínalas primero.");
        }
        return "redirect:/cargos";
    }
}