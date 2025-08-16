package com.cinemagicNew.cinemagic.service;

import com.cinemagicNew.cinemagic.dto.ClienteRequestDTO;
import com.cinemagicNew.cinemagic.dto.ClienteResponseDTO;

import java.util.List;

public interface UsuarioService {

    ClienteResponseDTO crearUsuario(ClienteRequestDTO dto);

    List<ClienteResponseDTO> listarUsuarios();

    ClienteResponseDTO obtenerUsuarioPorId(Long id);

    ClienteResponseDTO actualizarUsuario(Long id, ClienteRequestDTO dto);

    void eliminarUsuario(Long id);

    // Nuevo método para verificar si un usuario es administrador
    boolean esAdmin(Long usuarioId);
}
