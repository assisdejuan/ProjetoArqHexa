package dominio.porta.saida;

import dominio.modelo.Consulta;

import java.util.List;
import java.util.Optional;

public interface PortaRepositorioConsulta {

    Optional<Consulta> buscarPorId(String id);

    void salvar(Consulta consulta);

    List<Consulta> buscarPorAnimal(String animalId);

    List<Consulta> buscarPorVeterinario(String veterinarioId);
}
