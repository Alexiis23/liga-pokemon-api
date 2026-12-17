package es.daw.ligapokemonapi.repository;

import es.daw.ligapokemonapi.entity.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {

    //CONSULTAS DERIVADAS
    boolean existsByNombre(String nombre);

}
