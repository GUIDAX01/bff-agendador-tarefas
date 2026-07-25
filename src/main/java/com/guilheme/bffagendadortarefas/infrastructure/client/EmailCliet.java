package com.guilheme.bffagendadortarefas.infrastructure.client;

import com.guilheme.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "notificacao", url = "${notificacao.url}")
public interface EmailCliet {

   @PostMapping
   void enviarEmail(@RequestBody TarefasDTOResponse dto);

      }

