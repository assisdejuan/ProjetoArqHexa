package infraestrutura.adaptador.persistencia;

import dominio.modelo.Consulta;
import dominio.porta.saida.PortaRepositorioConsulta;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class RepositorioConsultaEmMemoria implements PortaRepositorioConsulta {

    private final Map<String, Consulta> armazenamento = new HashMap<>();

    @Override
    public Optional<Consulta> buscarPorId(String id) {
        return Optional.ofNullable(armazenamento.get(id));
    }

    @Override
    public void salvar(Consulta consulta) {
        armazenamento.put(consulta.getId(), consulta);
    }

    @Override
    public List<Consulta> buscarPorAnimal(String animalId) {
        return armazenamento.values().stream()
                .filter(c -> c.getAnimal().getId().equals(animalId))
                .collect(Collectors.toList());
    }

    @Override
    public List<Consulta> buscarPorVeterinario(String veterinarioId) {
        return armazenamento.values().stream()
                .filter(c -> c.getVeterinario().getId().equals(veterinarioId))
                .collect(Collectors.toList());
    }
}
