package infraestrutura.adaptador.persistencia;

import dominio.modelo.Veterinario;
import dominio.porta.saida.PortaRepositorioVeterinario;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class RepositorioVeterinarioEmMemoria implements PortaRepositorioVeterinario {

    private final Map<String, Veterinario> armazenamento = new HashMap<>();

    @Override
    public Optional<Veterinario> buscarPorId(String id) {
        return Optional.ofNullable(armazenamento.get(id));
    }

    @Override
    public void salvar(Veterinario veterinario) {
        armazenamento.put(veterinario.getId(), veterinario);
    }
}
