package com.utc.PFinalAE.controller;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.utc.PFinalAE.model.Cargo;
import com.utc.PFinalAE.service.CargoService;

@Controller
@RequestMapping("/cargos")
public class CargoController {

    private final CargoService cargoService;

    // Inyección por constructor (recomendado)
    public CargoController(CargoService cargoService) {
        this.cargoService = cargoService;
    }

    // LISTAR: Muestra todos los cargos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cargos", cargoService.listar());
        return "cargos/lista";
    }

    // FORMULARIO NUEVO: Prepara un objeto Cargo vacío
    @GetMapping("/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("cargo", new Cargo());
        return "cargos/form";
    }

    // GUARDAR: Aquí es donde ocurre la validación mágica
    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("cargo") Cargo cargo,
                          BindingResult result,
                          org.springframework.web.servlet.mvc.support.RedirectAttributes flash,
                          Model model) {

        if (result.hasErrors()) {
            return "cargos/form";
        }

        cargoService.guardar(cargo);
        flash.addFlashAttribute("success", "¡Cargo guardado con éxito!");
        return "redirect:/cargos";
    }

    // EDITAR: Busca un cargo existente para cargarlo en el formulario
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("cargo", cargoService.obtenerPorId(id));
        return "cargos/form";
    }

    // ELIMINAR: Borra por ID
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, org.springframework.web.servlet.mvc.support.RedirectAttributes flash) {
        cargoService.eliminar(id);
        flash.addFlashAttribute("info", "Cargo eliminado correctamente");
        return "redirect:/cargos";
    }
}