package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.MetodoPagoRequestDTO;
import com.cinemagicNew.cinemagic.dto.MetodoPagoResponseDTO;

public interface TransaccionService {
    MetodoPagoResponseDTO crearTransaccion(MetodoPagoRequestDTO dto);
}
