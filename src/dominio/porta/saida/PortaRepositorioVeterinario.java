package dominio.porta.saida;

import dominio.modelo.Veterinario;

import java.util.Optional;

public interface PortaRepositorioVeterinario {

    Optional<Veterinario> buscarPorId(String id);

    void salvar(Veterinario veterinario);
}
