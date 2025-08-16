package com.cinemagicNew.cinemagic.mapper;

import com.cinemagicNew.cinemagic.dto.ClienteRequestDTO;
import com.cinemagicNew.cinemagic.dto.ClienteResponseDTO;
import com.cinemagicNew.cinemagic.model.Cliente;
import com.cinemagicNew.cinemagic.model.UsuarioRol;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    // Convierte DTO de entrada a entidad Usuario
    public Cliente toEntity(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        cliente.setPassword(dto.getPassword());

        if (dto.getRol() != null) {
            cliente.setRol(UsuarioRol.valueOf(dto.getRol().toUpperCase()));
        } else {
            cliente.setRol(UsuarioRol.USUARIO); // Rol por defecto
        }

        return cliente;
    }

    // Convierte entidad Usuario a DTO de salida
    public ClienteResponseDTO toDTO(Cliente cliente) {
        ClienteResponseDTO dto = new ClienteResponseDTO();
        dto.setId(cliente.getId());
        dto.setNombre(cliente.getNombre());
        dto.setEmail(cliente.getEmail());
        dto.setRol(cliente.getRol() != null ? cliente.getRol().name() : null);
        return dto;
    }

    // Actualiza entidad existente con DTO
    public void actualizarEntidad(Cliente cliente, ClienteRequestDTO dto) {
        cliente.setNombre(dto.getNombre());
        cliente.setEmail(dto.getEmail());
        if (dto.getPassword() != null) {
            cliente.setPassword(dto.getPassword());
        }
        if (dto.getRol() != null) {
            cliente.setRol(UsuarioRol.valueOf(dto.getRol().toUpperCase()));
        }
    }
}
