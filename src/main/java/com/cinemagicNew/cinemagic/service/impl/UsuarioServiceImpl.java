package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.ClienteRequestDTO;
import com.cinemagicNew.cinemagic.dto.ClienteResponseDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.ClienteMapper;
import com.cinemagicNew.cinemagic.model.Cliente;
import com.cinemagicNew.cinemagic.model.UsuarioRol;
import com.cinemagicNew.cinemagic.repository.ClienteRepository;
import com.cinemagicNew.cinemagic.service.UsuarioService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    public UsuarioServiceImpl(ClienteRepository clienteRepository, ClienteMapper clienteMapper) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public ClienteResponseDTO crearUsuario(ClienteRequestDTO dto) {
        Cliente cliente = clienteMapper.toEntity(dto);
        return clienteMapper.toDTO(clienteRepository.save(cliente));
    }

    @Override
    public List<ClienteResponseDTO> listarUsuarios() {
        return clienteRepository.findAll().stream()
                .map(clienteMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ClienteResponseDTO obtenerUsuarioPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + id));
        return clienteMapper.toDTO(cliente);
    }

    @Override
    public ClienteResponseDTO actualizarUsuario(Long id, ClienteRequestDTO dto) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + id));
        clienteMapper.actualizarEntidad(cliente, dto);
        return clienteMapper.toDTO(clienteRepository.save(cliente));
    }

    @Override
    public void eliminarUsuario(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Usuario no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }

    @Override
    public boolean esAdmin(Long usuarioId) {
        Cliente cliente = clienteRepository.findById(usuarioId)
                .orElseThrow(() -> new RecursoNoEncontradoException("Usuario no encontrado con id: " + usuarioId));
        return cliente.getRol() == UsuarioRol.ADMIN;
    }
}
