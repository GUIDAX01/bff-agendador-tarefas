package com.guilheme.bffagendadortarefas.business;

import com.guilheme.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.out.ViaCepDTOResponse;
import com.guilheme.bffagendadortarefas.infrastructure.client.UsuarioCliet;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioCliet cliet;

    public UsuarioDTORequest salvaUsuario(UsuarioDTORequest usuarioDTO){
        return cliet.salvaUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginDTORequest dto){
        return cliet.login(dto);
    }

    public UsuarioDTORequest buscarUsuarioPorEmail(String email, String token){
        return cliet.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token){
        cliet.deletaUsuarioPorEmail(email, token);
    }

    public UsuarioDTORequest atualizaDadosUsuario(String token, UsuarioDTORequest dto){
        return cliet.atualizandoDadosUsuario(dto, token);
    }

    public EnderecoDTORequest atualizarEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token){
        return cliet.atualizaEndereco(enderecoDTO, idEndereco, token);
    }

    public TelefoneDTORequest atualizaTelefone(Long idTelefone, TelefoneDTORequest dto, String token){
        return cliet.atualizaTelefone(dto, idTelefone, token);
    }

    public EnderecoDTORequest cadastraEndereco(String token, EnderecoDTORequest dto){
        return cliet.cadastraEndereco(dto, token);

    }

    public TelefoneDTORequest cadastraTelefone(String token, TelefoneDTORequest dto){
        return cliet.cadastraTelefone(dto, token);
    }

    public ViaCepDTOResponse buscarEnderecoPorCep(String cep){
        return cliet.buscarDadosCep(cep);
    }

}
