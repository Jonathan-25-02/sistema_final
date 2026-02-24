package com.utc.PFinalAE.service;

import java.util.List;
import com.utc.PFinalAE.model.Cargo;

public interface CargoService {

    List<Cargo> listar();

    Cargo guardar(Cargo cargo);

    Cargo obtenerPorId(Long id);

    void eliminar(Long id);
}