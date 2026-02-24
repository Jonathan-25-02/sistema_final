package com.utc.PFinalAE.service;

import java.util.List;
import com.utc.PFinalAE.model.ActividadesEspecificasCargo;

public interface ActividadesEspecificasCargoService {

    List<ActividadesEspecificasCargo> listar();
    ActividadesEspecificasCargo guardar(ActividadesEspecificasCargo act);
    ActividadesEspecificasCargo obtenerPorId(Long id);
    void eliminar(Long id);
}