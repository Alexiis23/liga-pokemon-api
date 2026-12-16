package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.dto.PokemonUpdateRequest;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import es.daw.ligapokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    public List<Pokemon> listar() {
        return pokemonRepository.findAll();
    }

    public Pokemon buscarPorId(Long id) {
        return pokemonRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el Pokémon con id " + id));
    }

    public List<Pokemon> buscarPorEntrenador(Long entrenadorId) {

        //Reglas de negocio y validaciones
        //1. Comprobar que el entrenador existe

        if (!entrenadorRepository.existsById(entrenadorId)) {
            throw new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId);
        }

        //2. Obtener del repositorio los datos (lista de pokemon por id de entrenador)

        return pokemonRepository.findByEntrenadorId(entrenadorId);
    }

    public Pokemon capturar(Pokemon pokemon, Long entrenadorId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el entrenador con id " + entrenadorId));

        pokemon.setFechaCaptura(LocalDate.now());
        entrenador.addPokemon(pokemon);
        return pokemonRepository.save(pokemon);
    }

    public Pokemon entrenar(Long id, PokemonUpdateRequest request) {
        Pokemon pokemon = buscarPorId(id);
        pokemon.setApodo(request.apodo());
        pokemon.setNivel(request.nivel());
        return pokemonRepository.save(pokemon);
    }

    public void liberar(Long id) {
        Pokemon pokemon = buscarPorId(id);
        pokemonRepository.delete(pokemon);
    }
}


