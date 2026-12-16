package es.daw.ligapokemonapi.service;

import es.daw.ligapokemonapi.dto.EntrenadorRequest;
import es.daw.ligapokemonapi.entity.Entrenador;
import es.daw.ligapokemonapi.exception.EntrenadorDuplicadoException;
import es.daw.ligapokemonapi.exception.RecursoNoEncontradoException;
import es.daw.ligapokemonapi.repository.EntrenadorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;

    public List<Entrenador> listar() {

        return entrenadorRepository.findAll();
    }

    public Entrenador findById(Long id) {

        return entrenadorRepository.findById(id).orElseThrow(() ->
                new RecursoNoEncontradoException("No existe el entrenador con id " +  id));
    }

    public Entrenador alta(EntrenadorRequest request) {

        Optional<Entrenador> entrenadorExistente = entrenadorRepository.findById(request.id());

        if (entrenadorExistente.isPresent()) {
            throw new EntrenadorDuplicadoException("Ya existe un entrenador con el nombre " + request.nombre());
        }

        Entrenador entrenador = Entrenador.builder()
                .nombre(request.nombre())
                .ciudad(request.ciudad())
                .build();

        return entrenadorRepository.save(entrenador);
    }

}
