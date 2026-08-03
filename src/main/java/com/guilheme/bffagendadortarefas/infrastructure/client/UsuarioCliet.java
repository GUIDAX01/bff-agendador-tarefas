package com.guilheme.bffagendadortarefas.infrastructure.client;

import com.guilheme.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.out.ViaCepDTOResponse;
import com.guilheme.bffagendadortarefas.infrastructure.client.config.FeignConfig;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//Ele se comporta como se fosse o Postman
@FeignClient(value = "usuario", url = "${usuario.url}", configuration = FeignConfig.class)
public interface UsuarioCliet {

    @GetMapping
    UsuarioDTORequest buscaUsuarioPorEmail(@RequestParam("email") String email,
                                           @RequestHeader("Authorization") String token);

    @PostMapping
    UsuarioDTORequest salvaUsuario(@RequestBody UsuarioDTORequest usuarioDTO);

    @PostMapping("/login")
    String login (@RequestBody LoginDTORequest loginDTO);

    @DeleteMapping("/{email}")
    void deletaUsuarioPorEmail(@PathVariable String email,
                                    @RequestHeader("Authorization") String token);

    @PutMapping
    UsuarioDTORequest atualizandoDadosUsuario(@RequestBody UsuarioDTORequest dto,
                                              @RequestHeader("Authorization") String token);

    @PutMapping("/endereco")
    EnderecoDTORequest atualizaEndereco(@RequestBody EnderecoDTORequest dto,
                                        @RequestParam("id") Long id,
                                        @RequestHeader("Authorization") String token);

    @PutMapping("/telefone")
    TelefoneDTORequest atualizaTelefone(@RequestBody TelefoneDTORequest dto,
                                        @RequestParam("id") Long id,
                                        @RequestHeader("Authorization") String token);

    @PostMapping("/endereco")
    EnderecoDTORequest cadastraEndereco(@RequestBody EnderecoDTORequest dto,
                                        @RequestHeader("Authorization") String token);

    @PostMapping("/telefone")
    TelefoneDTORequest cadastraTelefone(@RequestBody TelefoneDTORequest dto,
                                        @RequestHeader("Authorization") String token);

    @GetMapping("/endereco/{cep}")
    ViaCepDTOResponse buscarDadosCep(@PathVariable("cep") String cep);

}

