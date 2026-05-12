package infraestrutura.adaptador.persistencia;

import dominio.modelo.Animal;
import dominio.porta.saida.PortaRepositorioAnimal;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RepositorioAnimalEmMemoria implements PortaRepositorioAnimal {

    private final Map<String, Animal> armazenamento = new HashMap<>();

    @Override
    public Optional<Animal> buscarPorId(String id) {
        return Optional.ofNullable(armazenamento.get(id));
    }

    @Override
    public void salvar(Animal animal) {
        armazenamento.put(animal.getId(), animal);
    }
}
