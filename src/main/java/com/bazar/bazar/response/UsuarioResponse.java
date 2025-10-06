package com.bazar.bazar.response;

import java.util.UUID;

import com.bazar.bazar.model.Usuario; 

public record UsuarioResponse(
    UUID id,
    String nome,
    String email,
    String cpf,
    String cnpj,
    String telefone,
    String foto, 
    Long pontos,
    Boolean loja
) {

    public UsuarioResponse(Usuario usuario) {
        this(
            usuario.getId(),
            usuario.getNome(),
            usuario.getEmail(),
            usuario.getCpf(),
            usuario.getCnpj(),
            usuario.getTelefone(),
            usuario.getFoto(),
            usuario.getPontos(),
            usuario.getLoja()
        );
    }
}