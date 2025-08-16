package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Asiento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AsientoRepository extends JpaRepository {
    //Método para buscar asientos por sala
    List<Asiento> findBySalaId(Long salaId);
}
