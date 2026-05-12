package dominio.porta.entrada;

import dominio.enumeracao.TipoConsulta;
import dominio.modelo.Consulta;

import java.time.LocalDateTime;
import java.util.List;

public interface PortaAgendaConsulta {

    Consulta agendarConsulta(String animalId, String veterinarioId,
                             LocalDateTime dataHora, TipoConsulta tipo);

    Consulta realizarConsulta(String consultaId, String observacoes);

    void cancelarConsulta(String consultaId);

    List<Consulta> obterHistoricoAnimal(String animalId);

    List<Consulta> obterAgendaVeterinario(String veterinarioId);
}
