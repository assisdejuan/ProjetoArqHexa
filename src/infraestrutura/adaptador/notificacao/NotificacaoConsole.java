package infraestrutura.adaptador.notificacao;

import dominio.modelo.Consulta;
import dominio.porta.saida.PortaNotificacaoTutor;

import java.time.format.DateTimeFormatter;

public class NotificacaoConsole implements PortaNotificacaoTutor {

    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public void notificarAgendamento(Consulta consulta) {
        System.out.println("=== NOTIFICACAO DE AGENDAMENTO ===");
        System.out.println("Tutor    : " + consulta.getAnimal().getTutor());
        System.out.println("Animal   : " + consulta.getAnimal().getNome());
        System.out.println("Data/Hora: " + consulta.getDataHora().format(FORMATO));
        System.out.println("Vet.     : " + consulta.getVeterinario().getNome());
        System.out.println("Tipo     : " + consulta.getTipo());
        System.out.println("==================================\n");
    }

    @Override
    public void notificarCancelamento(Consulta consulta) {
        System.out.println("=== NOTIFICACAO DE CANCELAMENTO ===");
        System.out.println("Tutor    : " + consulta.getAnimal().getTutor());
        System.out.println("Animal   : " + consulta.getAnimal().getNome());
        System.out.println("Data/Hora: " + consulta.getDataHora().format(FORMATO));
        System.out.println("Vet.     : " + consulta.getVeterinario().getNome());
        System.out.println("Tipo     : " + consulta.getTipo());
        System.out.println("===================================\n");
    }
}
