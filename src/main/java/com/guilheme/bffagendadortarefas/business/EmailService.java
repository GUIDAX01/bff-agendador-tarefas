package com.guilheme.bffagendadortarefas.business;


import com.guilheme.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.guilheme.bffagendadortarefas.infrastructure.client.EmailCliet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailCliet emailCliet;

    public void enviaEmail(TarefasDTOResponse dto){
        emailCliet.enviarEmail(dto);
    }

}
