package com.utc.PFinalAE.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat; // <--- FALTA ESTE IMPORT
import java.time.LocalDateTime;

@Entity
@Table(name = "actividades_especificas_cargo")
public class ActividadesEspecificasCargo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo_actespcar")
    private Long id;

    @NotNull(message = "El cargo es obligatorio")
    @ManyToOne
    @JoinColumn(name = "codigo_car") 
    private Cargo cargo;

    @NotBlank(message = "La descripción no puede estar vacía")
    @Column(name = "descripcion_actespcar")
    private String descripcion;

    @Column(name = "estado_actespcar")
    private Integer estado; 

    @Column(name = "creacion_actespcar", updatable = false)
    @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") 
    private LocalDateTime fechaCreacion;

    @Column(name = "codigo_est")
    private Integer codigoEst; 

    @PrePersist
    protected void onCreate() {
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDateTime.now();
        }
        // Valor por defecto para evitar errores de base de datos
        if (this.estado == null) {
            this.estado = 1; 
        }
    }

    // --- GETTERS Y SETTERS ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo cargo) { this.cargo = cargo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Integer getEstado() { return estado; }
    public void setEstado(Integer estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Integer getCodigoEst() { return codigoEst; }
    public void setCodigoEst(Integer codigoEst) { this.codigoEst = codigoEst; }
}