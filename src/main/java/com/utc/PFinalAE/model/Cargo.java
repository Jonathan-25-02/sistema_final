package com.utc.PFinalAE.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

@Entity
@Table(name = "cargo")
public class Cargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_car")
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Column(name = "nombre_car")
    private String nombre;

    @NotBlank(message = "El área es obligatoria")
    @Column(name = "area_car")
    private String area;

    @Column(name = "estado_car")
    private String estado;

    @NotBlank(message = "El macroproceso es obligatorio")
    @Column(name = "macroproceso_car")
    private String macroproceso;

    @Column(name = "grupo_riesgo_car")
    private String grupoRiesgo;

    @NotBlank(message = "El nivel de riesgo es obligatorio (Alto, Medio, Bajo)")
    @Column(name = "nivel_riesgo_car")
    private String nivelRiesgo;

    @Column(name = "mision_car", length = 1000)
    private String mision;

    @OneToMany(mappedBy = "cargo")
    private List<ActividadesEspecificasCargo> actividades;

    // --- IMPORTANTE: Agrega los Getters y Setters de los campos nuevos ---
    public String getMacroproceso() { return macroproceso; }
    public void setMacroproceso(String macroproceso) { this.macroproceso = macroproceso; }

    public String getGrupoRiesgo() { return grupoRiesgo; }
    public void setGrupoRiesgo(String grupoRiesgo) { this.grupoRiesgo = grupoRiesgo; }

    public String getNivelRiesgo() { return nivelRiesgo; }
    public void setNivelRiesgo(String nivelRiesgo) { this.nivelRiesgo = nivelRiesgo; }

    // (Mantén los anteriores que ya tenías)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getMision() { return mision; }
    public void setMision(String mision) { this.mision = mision; }
}