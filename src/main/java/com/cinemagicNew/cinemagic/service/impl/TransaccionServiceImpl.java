package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.MetodoPagoRequestDTO;
import com.cinemagicNew.cinemagic.dto.MetodoPagoResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.MetodoPagoMapper;
import com.cinemagicNew.cinemagic.model.Boleto;
import com.cinemagicNew.cinemagic.model.MetodoPago;
import com.cinemagicNew.cinemagic.repository.BoletoRepository;
import com.cinemagicNew.cinemagic.repository.MetodoPagoRepository;
import com.cinemagicNew.cinemagic.service.TransaccionService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransaccionServiceImpl implements TransaccionService {

    private final MetodoPagoRepository metodoPagoRepository;
    private final BoletoRepository boletoRepository;

    public TransaccionServiceImpl(MetodoPagoRepository metodoPagoRepository, BoletoRepository boletoRepository) {
        this.metodoPagoRepository = metodoPagoRepository;
        this.boletoRepository = boletoRepository;
    }

    @Override
    public MetodoPagoResponseDTO crearTransaccion(MetodoPagoRequestDTO dto) {
        Boleto boleto = boletoRepository.findById(dto.getBoletoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Boleto no encontrado"));

        MetodoPago metodoPago = new MetodoPago();
        metodoPago.setBoleto(boleto);
        metodoPago.setNumeroTarjeta(dto.getNumeroTarjeta());
        metodoPago.setTitular(dto.getTitular());
        metodoPago.setNip(dto.getNip());
        metodoPago.setFecha(LocalDateTime.now());

        return MetodoPagoMapper.toDTO(metodoPagoRepository.save(metodoPago));
    }
}
