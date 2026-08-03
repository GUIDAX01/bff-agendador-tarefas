package com.guilheme.bffagendadortarefas.infrastructure.client;

import com.guilheme.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.guilheme.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

//Ele se comporta como se fosse o Postman
@FeignClient(value = "agendador-tarefas", url = "${agendador-tarefas.url}")
public interface TarefasCliet {

    @PostMapping
    TarefasDTOResponse gravarTarefas(@RequestBody TarefasDTORequest dto,
                                     @RequestHeader("Authorization") String token);

    @GetMapping("/eventos")
    List<TarefasDTOResponse> buscarListaDeTarefasPorPeriodo(
            @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy HH:mm:ss") LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(pattern = "dd-MM-yyyy HH:mm:ss") LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefasDTOResponse> buscarTarefasPorEmail(@RequestHeader("Authorization") String token);

    @DeleteMapping
    void deletaTarefaPorId(@RequestParam("id") String id,
                           @RequestHeader("Authorization") String token);

    @PatchMapping
    TarefasDTOResponse alteraStatusNotificacao(@RequestParam("status") StatusNotificacaoEnum status,
                                               @RequestParam("id") String id,
                                               @RequestHeader("Authorization") String token);

    @PutMapping
    TarefasDTOResponse upadateTarefas(@RequestBody TarefasDTORequest dto,
                                      @RequestParam("id") String id,
                                      @RequestHeader("Authorization") String token);

      }

