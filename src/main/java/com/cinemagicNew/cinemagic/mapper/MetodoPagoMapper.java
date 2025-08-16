package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.MetodoPagoResponseDTO;
import com.cinemagicNew.cinemagic.model.MetodoPago;

public class MetodoPagoMapper {

    public static MetodoPagoResponseDTO toDTO(MetodoPago metodoPago) {
        MetodoPagoResponseDTO dto = new MetodoPagoResponseDTO();
        dto.setId(metodoPago.getId());
        dto.setTitular(metodoPago.getTitular());
        dto.setFecha(metodoPago.getFecha());
        dto.setBoletoId(metodoPago.getBoleto().getId());
        return dto;
    }
}
