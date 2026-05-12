package dominio.porta.saida;

import dominio.modelo.Consulta;

public interface PortaNotificacaoTutor {

    void notificarAgendamento(Consulta consulta);

    void notificarCancelamento(Consulta consulta);
}
