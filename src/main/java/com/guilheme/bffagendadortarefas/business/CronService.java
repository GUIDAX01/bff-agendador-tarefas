package com.guilheme.bffagendadortarefas.business;

import com.guilheme.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.guilheme.bffagendadortarefas.business.dto.out.TarefasDTOResponse;
import com.guilheme.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CronService {

    private final TarefasService tarefasService;
    private final EmailService emailService;
    private final UsuarioService usuarioService;

    @Value("${usuario.email}")
    private String email;

    @Value("${usuario.senha}")
    private String senha;

    //O Cron não se passa paramêtro
    @Scheduled(cron = "${cron.horario}")
    public void bucaTarefasProximaHora(){

        String token = login(converterParaReuqestDTO());
        log.info("Iniciada a busca de tarefas");
        LocalDateTime horaFutura = LocalDateTime.now().plusHours(1);
        LocalDateTime horaFuturaMaisCinco = LocalDateTime.now().plusHours(1).plusMinutes(5);

        List<TarefasDTOResponse>listaTarefas = tarefasService.buscaTarefasAgendadasPorPeriodo(horaFutura,
                horaFuturaMaisCinco, token);
        log.info("Tarefas encontradas " + listaTarefas);
        listaTarefas.forEach(tarefa -> {
            emailService.enviaEmail(tarefa);
            log.info("Email enviado para o usuário " + tarefa.getEmailUsuario());
            tarefasService.alteraStatus(
                        StatusNotificacaoEnum.NOTIFICADO,
                        tarefa.getId(),
                        token);
            }

        );
        log.info("Finaliza a busca e notificação de tarefas");
    }

    public String login(LoginDTORequest dto){
        return usuarioService.loginUsuario(dto);
    }

    public LoginDTORequest converterParaReuqestDTO(){
        return LoginDTORequest.builder()
                .email(email)
                .senha(senha)
                .build();
    }
}
