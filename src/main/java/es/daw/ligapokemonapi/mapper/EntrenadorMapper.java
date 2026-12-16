package es.daw.ligapokemonapi.mapper;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.dto.EntrenadorResponse;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class EntrenadorMapper {

    public EntrenadorResponse toDto(Entrenador entrenador) {
        return new EntrenadorResponse(
                entrenador.getId(),
                entrenador.getNombre(),
                entrenador.getCiudad(),
                entrenador.getPokemon()
        );
    }

    public Entrenador toEntity(EntrenadorRequest response) {
        return Entrenador.builder()
                .id(response.id())
                .nombre(response.nombre())
                .ciudad(response.ciudad())
                .build();
    }
}
