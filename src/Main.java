import dominio.enumeracao.TipoConsulta;
import dominio.modelo.Animal;
import dominio.modelo.Consulta;
import dominio.modelo.Veterinario;
import dominio.porta.entrada.PortaAgendaConsulta;
import dominio.porta.saida.PortaNotificacaoTutor;
import dominio.porta.saida.PortaRepositorioAnimal;
import dominio.porta.saida.PortaRepositorioConsulta;
import dominio.porta.saida.PortaRepositorioVeterinario;
import dominio.servico.ServicoAgendaConsulta;
import infraestrutura.adaptador.notificacao.NotificacaoConsole;
import infraestrutura.adaptador.notificacao.NotificacaoCsv;
import infraestrutura.adaptador.persistencia.RepositorioAnimalEmMemoria;
import infraestrutura.adaptador.persistencia.RepositorioConsultaEmMemoria;
import infraestrutura.adaptador.persistencia.RepositorioVeterinarioEmMemoria;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // repositorios compartilhados entre os dois servicos
        PortaRepositorioAnimal animalRepo = new RepositorioAnimalEmMemoria();
        PortaRepositorioVeterinario veterinarioRepo = new RepositorioVeterinarioEmMemoria();
        PortaRepositorioConsulta consultaRepo = new RepositorioConsultaEmMemoria();

        // passo 1 - cadastrar dois animais com tutores distintos
        Animal rex = new Animal("A001", "Rex", "Cao", "Labrador",
                LocalDate.of(2019, 3, 10), "Joao Silva");
        Animal mia = new Animal("A002", "Mia", "Gato", "Persa",
                LocalDate.of(2021, 7, 22), "Ana Souza");
        animalRepo.salvar(rex);
        animalRepo.salvar(mia);
        System.out.println("Animais cadastrados: " + rex.getNome() + " (" + rex.calcularIdadeEmAnos()
                + " anos) e " + mia.getNome() + " (" + mia.calcularIdadeEmAnos() + " anos)\n");

        // passo 2 - cadastrar dois veterinarios com especialidades diferentes
        Veterinario drCarlos = new Veterinario("V001", "Dr. Carlos Mendes",
                "CRMV-GO 1234", "Clinica Geral");
        Veterinario draFernanda = new Veterinario("V002", "Dra. Fernanda Lima",
                "CRMV-GO 5678", "Dermatologia");
        veterinarioRepo.salvar(drCarlos);
        veterinarioRepo.salvar(draFernanda);
        System.out.println("Veterinarios cadastrados: " + drCarlos.getNome()
                + " e " + draFernanda.getNome() + "\n");

        // passo 3 - agendar consulta de ROTINA com NotificacaoConsole
        PortaNotificacaoTutor console = new NotificacaoConsole();
        PortaAgendaConsulta servicoConsole = new ServicoAgendaConsulta(
                animalRepo, veterinarioRepo, consultaRepo, console);

        Consulta c1 = servicoConsole.agendarConsulta("A001", "V001",
                LocalDateTime.of(2025, 6, 10, 9, 0), TipoConsulta.ROTINA);

        // passo 4 - agendar consulta de EMERGENCIA com NotificacaoCsv
        PortaNotificacaoTutor csv = new NotificacaoCsv();
        PortaAgendaConsulta servicoCsv = new ServicoAgendaConsulta(
                animalRepo, veterinarioRepo, consultaRepo, csv);

        Consulta c2 = servicoCsv.agendarConsulta("A002", "V002",
                LocalDateTime.of(2025, 6, 10, 10, 30), TipoConsulta.EMERGENCIA);

        // passo 5 - realizar a primeira consulta
        System.out.println("--- Realizando consulta de " + rex.getNome() + " ---");
        Consulta c1Realizada = servicoConsole.realizarConsulta(c1.getId(),
                "Animal saudavel, vacinacao em dia. Retorno recomendado em 6 meses.");
        System.out.println("Situacao apos realizar: " + c1Realizada.getSituacao());
        System.out.println("Dr. Carlos apos realizar: "
                + veterinarioRepo.buscarPorId("V001").get().getSituacao() + "\n");

        // passo 6 - cancelar a segunda consulta e verificar liberacao do veterinario
        System.out.println("--- Cancelando consulta de " + mia.getNome() + " ---");
        servicoCsv.cancelarConsulta(c2.getId());
        Veterinario vetApos = veterinarioRepo.buscarPorId("V002").get();
        System.out.println("Dra. Fernanda apos cancelamento: " + vetApos.getSituacao() + "\n");

        // passo 7 - historico de consultas do primeiro animal
        System.out.println("--- Historico de " + rex.getNome() + " ---");
        List<Consulta> historico = servicoConsole.obterHistoricoAnimal("A001");
        for (Consulta c : historico) {
            System.out.printf("ID: %.8s | Tipo: %s | Situacao: %s%n",
                    c.getId(), c.getTipo(), c.getSituacao());
        }
        System.out.println();

        // passo 8 - agenda do primeiro veterinario
        System.out.println("--- Agenda de " + drCarlos.getNome() + " ---");
        List<Consulta> agenda = servicoConsole.obterAgendaVeterinario("V001");
        for (Consulta c : agenda) {
            System.out.printf("Animal: %s | Tipo: %s | Situacao: %s%n",
                    c.getAnimal().getNome(), c.getTipo(), c.getSituacao());
        }
    }
}
