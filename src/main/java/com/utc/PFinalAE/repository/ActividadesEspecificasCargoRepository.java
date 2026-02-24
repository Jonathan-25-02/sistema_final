package com.utc.PFinalAE.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.utc.PFinalAE.model.ActividadesEspecificasCargo;
import java.util.List;

public interface ActividadesEspecificasCargoRepository 
        extends JpaRepository<ActividadesEspecificasCargo, Long> {

    List<ActividadesEspecificasCargo> findByCargoId(Long cargoId);
}