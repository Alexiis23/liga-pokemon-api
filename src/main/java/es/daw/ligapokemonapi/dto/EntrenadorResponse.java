package es.daw.ligapokemonapi.dto;

public record EntrenadorResponse(
        Long id,
        String nombre,
        String ciudad,
        java.util.List<es.daw.ligapokemonapi.entity.Pokemon> pokemon
) {
}
