package com.utc.PFinalAE.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.utc.PFinalAE.model.ActividadesEspecificasCargo;
import com.utc.PFinalAE.repository.ActividadesEspecificasCargoRepository;
import com.utc.PFinalAE.service.ActividadesEspecificasCargoService;

@Service
public class ActividadesEspecificasCargoServiceImpl 
        implements ActividadesEspecificasCargoService {

    private final ActividadesEspecificasCargoRepository repository;

    public ActividadesEspecificasCargoServiceImpl(
            ActividadesEspecificasCargoRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ActividadesEspecificasCargo> listar() {
        return repository.findAll();
    }

    @Override
    public ActividadesEspecificasCargo guardar(ActividadesEspecificasCargo act) {
        return repository.save(act);
    }

    @Override
    public ActividadesEspecificasCargo obtenerPorId(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}