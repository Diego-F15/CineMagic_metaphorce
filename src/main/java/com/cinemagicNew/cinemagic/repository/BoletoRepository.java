package com.cinemagicNew.cinemagic.repository;

import com.cinemagicNew.cinemagic.model.Boleto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoletoRepository extends JpaRepository<Boleto, Long> {
    // Buscar boletos por id de usuario
    List<Boleto> findByUsuarioId(Long usuarioId);

    // Buscar boletos por id de funcion
    List<Boleto> findByFuncionId(Long funcionId);
}
