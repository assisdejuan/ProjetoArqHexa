package dominio.modelo;

import dominio.enumeracao.SituacaoConsulta;
import dominio.enumeracao.TipoConsulta;

import java.time.LocalDateTime;

public class Consulta {

    private final String id;
    private final Animal animal;
    private final Veterinario veterinario;
    private final LocalDateTime dataHora;
    private final TipoConsulta tipo;
    private SituacaoConsulta situacao;
    private String observacoes;

    public Consulta(String id, Animal animal, Veterinario veterinario,
                    LocalDateTime dataHora, TipoConsulta tipo) {
        this.id = id;
        this.animal = animal;
        this.veterinario = veterinario;
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.situacao = SituacaoConsulta.AGENDADA;
    }

    public void realizar(String observacoes) {
        if (situacao != SituacaoConsulta.AGENDADA) {
            throw new IllegalStateException(
                    "Consulta nao pode ser realizada. Situacao atual: " + situacao);
        }
        this.observacoes = observacoes;
        this.situacao = SituacaoConsulta.REALIZADA;
    }

    public void cancelar() {
        if (situacao != SituacaoConsulta.AGENDADA && situacao != SituacaoConsulta.REALIZADA) {
            throw new IllegalStateException(
                    "Consulta nao pode ser cancelada. Situacao atual: " + situacao);
        }
        this.situacao = SituacaoConsulta.CANCELADA;
    }

    public String getId() { return id; }
    public Animal getAnimal() { return animal; }
    public Veterinario getVeterinario() { return veterinario; }
    public LocalDateTime getDataHora() { return dataHora; }
    public TipoConsulta getTipo() { return tipo; }
    public SituacaoConsulta getSituacao() { return situacao; }
    public String getObservacoes() { return observacoes; }
}
