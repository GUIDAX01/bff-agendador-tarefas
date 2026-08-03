package com.guilheme.bffagendadortarefas.business;


import com.guilheme.bffagendadortarefas.business.dto.in.TarefasDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.guilheme.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import com.guilheme.bffagendadortarefas.infrastructure.client.TarefasCliet;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefasService {

    private final TarefasCliet tarefasCliet;

    public TarefasDTOResponse gravarTarefa(String token, TarefasDTORequest dto){
        return tarefasCliet.gravarTarefas(dto, token);
    }

    public List<TarefasDTOResponse> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial,
                                                                    LocalDateTime dataFinal,
                                                                    String token) {
        return tarefasCliet.buscarListaDeTarefasPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefasDTOResponse> buscaTarefasPorEmail(String token){
        return tarefasCliet.buscarTarefasPorEmail(token);
    }

    public void deletaTarefaPorId(String id, String token){
        tarefasCliet.deletaTarefaPorId(id, token);
    }

    public TarefasDTOResponse alteraStatus(StatusNotificacaoEnum status, String id, String token){
        return tarefasCliet.alteraStatusNotificacao(status, id, token);
    }

    public TarefasDTOResponse updateTarefas(TarefasDTORequest dto, String id, String token){
        return tarefasCliet.upadateTarefas(dto, id, token);

    }

}
