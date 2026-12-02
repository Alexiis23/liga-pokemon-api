package es.daw.ligapokemonapi.controller;

import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.entity.Pokemon;
import es.daw.ligapokemonapi.mapper.EntrenadorMapper;
import es.daw.ligapokemonapi.service.EntrenadorService;
import es.daw.ligapokemonapi.service.PokemonService;
import io.micrometer.common.KeyValues;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/entrenadores")
@RequiredArgsConstructor
public class EntrenadorRestController {

    private final EntrenadorService entrenadorService;
    private final EntrenadorMapper entrenadorMapper;

    @GetMapping
    public ResponseEntity<List<EntrenadorResponse>> listar() {

        List<Entrenador> entrenadores = entrenadorService.listar();
        List<EntrenadorResponse> respuestaResponse = new ArrayList<>();


        entrenadores.stream().forEach(entrenador -> {
            respuestaResponse.add(entrenadorMapper.toDto(entrenador));
        });

        return ResponseEntity.ok(respuestaResponse);
    }
}
