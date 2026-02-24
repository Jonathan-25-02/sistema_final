package com.utc.PFinalAE.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.utc.PFinalAE.model.Cargo;
import com.utc.PFinalAE.repository.CargoRepository;
import com.utc.PFinalAE.service.CargoService;

@Service
public class CargoServiceImpl implements CargoService {

    private final CargoRepository cargoRepository;

    public CargoServiceImpl(CargoRepository cargoRepository) {
        this.cargoRepository = cargoRepository;
    }

    @Override
    public List<Cargo> listar() {
        return cargoRepository.findAll();
    }

    @Override
    public Cargo guardar(Cargo cargo) {
        return cargoRepository.save(cargo);
    }

    @Override
    public Cargo obtenerPorId(Long id) {
        return cargoRepository.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        cargoRepository.deleteById(id);
    }
}