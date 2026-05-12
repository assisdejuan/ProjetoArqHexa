package dominio.servico;

import dominio.enumeracao.SituacaoConsulta;
import dominio.enumeracao.TipoConsulta;
import dominio.excecao.AnimalNaoEncontradoException;
import dominio.excecao.VeterinarioIndisponivelException;
import dominio.modelo.Animal;
import dominio.modelo.Consulta;
import dominio.modelo.Veterinario;
import dominio.porta.entrada.PortaAgendaConsulta;
import dominio.porta.saida.PortaNotificacaoTutor;
import dominio.porta.saida.PortaRepositorioAnimal;
import dominio.porta.saida.PortaRepositorioConsulta;
import dominio.porta.saida.PortaRepositorioVeterinario;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ServicoAgendaConsulta implements PortaAgendaConsulta {

    private final PortaRepositorioAnimal animalRepo;
    private final PortaRepositorioVeterinario veterinarioRepo;
    private final PortaRepositorioConsulta consultaRepo;
    private final PortaNotificacaoTutor notificacao;

    public ServicoAgendaConsulta(PortaRepositorioAnimal animalRepo,
                                  PortaRepositorioVeterinario veterinarioRepo,
                                  PortaRepositorioConsulta consultaRepo,
                                  PortaNotificacaoTutor notificacao) {
        this.animalRepo = animalRepo;
        this.veterinarioRepo = veterinarioRepo;
        this.consultaRepo = consultaRepo;
        this.notificacao = notificacao;
    }

    @Override
    public Consulta agendarConsulta(String animalId, String veterinarioId,
                                    LocalDateTime dataHora, TipoConsulta tipo) {
        Animal animal = animalRepo.buscarPorId(animalId)
                .orElseThrow(() -> new AnimalNaoEncontradoException(
                        "Animal nao encontrado com id: " + animalId));

        Veterinario veterinario = veterinarioRepo.buscarPorId(veterinarioId)
                .orElseThrow(() -> new VeterinarioIndisponivelException(
                        "Veterinario nao encontrado com id: " + veterinarioId));

        if (!veterinario.estaDisponivel()) {
            throw new VeterinarioIndisponivelException(
                    "Veterinario " + veterinario.getNome() + " nao esta disponivel");
        }

        veterinario.ocupar();
        veterinarioRepo.salvar(veterinario);

        Consulta consulta = new Consulta(UUID.randomUUID().toString(),
                animal, veterinario, dataHora, tipo);
        consultaRepo.salvar(consulta);
        notificacao.notificarAgendamento(consulta);

        return consulta;
    }

    @Override
    public Consulta realizarConsulta(String consultaId, String observacoes) {
        Consulta consulta = consultaRepo.buscarPorId(consultaId)
                .orElseThrow(() -> new RuntimeException(
                        "Consulta nao encontrada com id: " + consultaId));

        consulta.realizar(observacoes);

        Veterinario veterinario = veterinarioRepo.buscarPorId(consulta.getVeterinario().getId())
                .orElseThrow(() -> new RuntimeException("Veterinario associado nao encontrado"));
        veterinario.liberar();
        veterinarioRepo.salvar(veterinario);

        consultaRepo.salvar(consulta);
        return consulta;
    }

    @Override
    public void cancelarConsulta(String consultaId) {
        Consulta consulta = consultaRepo.buscarPorId(consultaId)
                .orElseThrow(() -> new RuntimeException(
                        "Consulta nao encontrada com id: " + consultaId));

        boolean eraAgendada = consulta.getSituacao() == SituacaoConsulta.AGENDADA;
        consulta.cancelar();

        if (eraAgendada) {
            Veterinario veterinario = veterinarioRepo.buscarPorId(consulta.getVeterinario().getId())
                    .orElseThrow(() -> new RuntimeException("Veterinario associado nao encontrado"));
            veterinario.liberar();
            veterinarioRepo.salvar(veterinario);
        }

        notificacao.notificarCancelamento(consulta);
        consultaRepo.salvar(consulta);
    }

    @Override
    public List<Consulta> obterHistoricoAnimal(String animalId) {
        return consultaRepo.buscarPorAnimal(animalId);
    }

    @Override
    public List<Consulta> obterAgendaVeterinario(String veterinarioId) {
        return consultaRepo.buscarPorVeterinario(veterinarioId);
    }
}
