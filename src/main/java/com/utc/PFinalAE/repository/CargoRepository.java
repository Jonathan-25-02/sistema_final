package com.utc.PFinalAE.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.utc.PFinalAE.model.Cargo;

public interface CargoRepository extends JpaRepository<Cargo, Long> {
}