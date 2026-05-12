package infraestrutura.adaptador.notificacao;

import dominio.modelo.Consulta;
import dominio.porta.saida.PortaNotificacaoTutor;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NotificacaoCsv implements PortaNotificacaoTutor {

    private static final String ARQUIVO = "notificacoes.csv";
    private static final String CABECALHO = "timestamp,tipo_evento,tutor,animal,veterinario,data_consulta";
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public void notificarAgendamento(Consulta consulta) {
        registrar("AGENDAMENTO", consulta);
    }

    @Override
    public void notificarCancelamento(Consulta consulta) {
        registrar("CANCELAMENTO", consulta);
    }

    private void registrar(String tipoEvento, Consulta consulta) {
        boolean arquivoNovo = !Files.exists(Paths.get(ARQUIVO));
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARQUIVO, true))) {
            if (arquivoNovo) {
                writer.println(CABECALHO);
            }
            writer.printf("%s,%s,%s,%s,%s,%s%n",
                    LocalDateTime.now().format(FORMATO),
                    tipoEvento,
                    consulta.getAnimal().getTutor(),
                    consulta.getAnimal().getNome(),
                    consulta.getVeterinario().getNome(),
                    consulta.getDataHora().format(FORMATO));
        } catch (IOException e) {
            System.err.println("Erro ao registrar no CSV: " + e.getMessage());
        }
    }
}
