package com.cinemagicNew.cinemagic.service.impl;

import com.cinemagicNew.cinemagic.dto.ClienteRequestDTO;
import com.cinemagicNew.cinemagic.exception.RecursoNoEncontradoException;
import com.cinemagicNew.cinemagic.mapper.ClienteMapper;
import com.cinemagicNew.cinemagic.model.Cliente;
import com.cinemagicNew.cinemagic.model.UsuarioRol;
import com.cinemagicNew.cinemagic.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UsuarioServiceImplTestUsuario {

    private ClienteRepository clienteRepository;
    private ClienteMapper clienteMapper;
    private UsuarioServiceImpl usuarioService;

    @BeforeEach
    public void setUp() {
        clienteRepository = mock(ClienteRepository.class);
        clienteMapper = new ClienteMapper(); // Puedes usar instancia real porque no tiene dependencias
        usuarioService = new UsuarioServiceImpl(clienteRepository, clienteMapper);
    }

    @Test
    public void testEsAdmin_UsuarioEsAdmin() {
        Cliente cliente = new Cliente(1L, "Carlos", "carlos@example.com", "12345", UsuarioRol.ADMIN);
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        boolean resultado = usuarioService.esAdmin(1L);

        assertTrue(resultado);
    }

    @Test
    public void testEsAdmin_UsuarioNoEsAdmin() {
        Cliente cliente = new Cliente(2L, "Ana", "ana@example.com", "12345", UsuarioRol.USUARIO);
        when(clienteRepository.findById(2L)).thenReturn(Optional.of(cliente));

        boolean resultado = usuarioService.esAdmin(2L);

        assertFalse(resultado);
    }

    @Test
    public void testEsAdmin_UsuarioNoExiste() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNoEncontradoException exception = assertThrows(
                RecursoNoEncontradoException.class,
                () -> usuarioService.esAdmin(99L)
        );

        assertEquals("Usuario no encontrado con id: 99", exception.getMessage());
    }

    @Test
    public void testCrearUsuario() {
        ClienteRequestDTO dto = new ClienteRequestDTO("Carlos", "carlos@example.com", "12345", "USUARIO");
        Cliente cliente = clienteMapper.toEntity(dto);
        Cliente clienteGuardado = new Cliente(1L, "Carlos", "carlos@example.com", "12345", UsuarioRol.USUARIO);

        when(clienteRepository.save(any(Cliente.class))).thenReturn(clienteGuardado);

        var resultado = usuarioService.crearUsuario(dto);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Carlos", resultado.getNombre());
        assertEquals("carlos@example.com", resultado.getEmail());
        assertEquals("USUARIO", resultado.getRol());
    }
}
