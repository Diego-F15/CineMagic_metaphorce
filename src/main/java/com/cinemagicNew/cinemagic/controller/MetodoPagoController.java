package com.cinemagicNew.cinemagic.controller;

import com.cinemagicNew.cinemagic.dto.MetodoPagoRequestDTO;
import com.cinemagicNew.cinemagic.dto.MetodoPagoResponseDTO;
import com.cinemagicNew.cinemagic.service.TransaccionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transacciones")
public class MetodoPagoController {

    private final TransaccionService transaccionService;

    public MetodoPagoController(TransaccionService transaccionService) {
        this.transaccionService = transaccionService;
    }

    @PostMapping
    public ResponseEntity<MetodoPagoResponseDTO> crearTransaccion(@RequestBody MetodoPagoRequestDTO dto) {
        return ResponseEntity.ok(transaccionService.crearTransaccion(dto));
    }
}
