package com.bazar.bazar.service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;

import com.bazar.bazar.model.Usuario;
import com.bazar.bazar.repositories.UsuarioRepository;

import java.util.UUID;

import org.junit.jupiter.api.Assertions;

import com.bazar.bazar.response.UsuarioResponse;

@ExtendWith(MockitoExtension.class)
public class UsuarioServiceTest {
    @InjectMocks
    private UsuarioService usuarioService;  

    @Mock
    private UsuarioRepository usuarioRepository;

    @Test
    @DisplayName("Deve retornar uma lista com um usuario")
    public void deveRetornarListaUsuarios(){

        Usuario usuario = new Usuario(UUID.randomUUID(),"Tony", "tony@tony", "123456", "", "9821431221", 0L, "","", false);
        Mockito.when(usuarioRepository.findAll()).thenReturn(Collections.singletonList(usuario));
        List<UsuarioResponse> usuarios = usuarioService.listarTodosUsuarios();
        System.out.println(usuarios);
        Assertions.assertEquals(1, usuarios.size());
    }

 //  public void deveLancarExcecaoQuando(){

//    }
   // void testListarTodosUsuarios() {
        
   // }
}
