package dominio.porta.saida;

import dominio.modelo.Animal;

import java.util.Optional;

public interface PortaRepositorioAnimal {

    Optional<Animal> buscarPorId(String id);

    void salvar(Animal animal);
}
