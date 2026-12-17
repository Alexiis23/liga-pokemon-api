package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.dto.PokemonResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.mapper.PokemonMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import es.daw.ligapokemonapi.service.PokemonService;
import io.micrometer.common.KeyValues;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;
    private final PokemonMapper pokemonMapper;
    private final PokemonService pokemonService;

    @GetMapping
    public ResponseEntity<List<EntrenadorResponse>> listar() {

        List<Entrenador> entrenadores = entrenadorService.listar();
        List<EntrenadorResponse> respuestaResponse = new ArrayList<>();


        entrenadores.stream().forEach(entrenador -> {
            respuestaResponse.add(entrenadorMapper.toDto(entrenador));
        });

        return ResponseEntity.ok(respuestaResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> findById(@PathVariable Long id) {

        return ResponseEntity.ok(entrenadorMapper.toDto(entrenadorService.findById(id)));

    }

    @GetMapping("/{id}/pokemons")
    public ResponseEntity<List<PokemonResponse>> findByIdPokemon(@PathVariable ("id") Long idEntrenador) {

        List<PokemonResponse> pokemonResponses = new ArrayList<>();

        pokemonService.buscarPorEntrenador(idEntrenador).forEach(pokemon -> {
            pokemonResponses.add(pokemonMapper.toDto(pokemon));
        });

        return ResponseEntity.ok(pokemonResponses);
    }

    @PostMapping
    public ResponseEntity<EntrenadorResponse> alta(@Valid @RequestBody EntrenadorRequest request) {

        Entrenador entrenador = entrenadorMapper.toEntity(request);
        Entrenador creado = entrenadorService.alta(entrenador);


        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(creado.getId())
                .toUri();

        return ResponseEntity.created(uri).body(entrenadorMapper.toDto(creado));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EntrenadorResponse> actualizar(@PathVariable Long id,
                                                        @Valid @RequestBody EntrenadorRequest request) {

        Entrenador entrenador = entrenadorMapper.toEntity(request);
        Entrenador actualizado = entrenadorService.actualizar(id, request);

        return ResponseEntity.ok(entrenadorMapper.toDto(actualizado));


    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        entrenadorService.eliminar(id);

        return ResponseEntity.noContent().build();
    }

}
