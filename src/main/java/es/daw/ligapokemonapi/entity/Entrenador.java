package es.daw.ligapokemonapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
//en los entity no se pone un @Data, ya que no queremos que se generen los metodos equals y hashcode,
// ya que si lo hacemos nos puede dar problemas con las relaciones entre entidades
@Entity
@Table(name = "entrenador")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Entrenador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String ciudad;

    @OneToMany(mappedBy = "entrenador")
    @Builder.Default
    private List<Pokemon> pokemon = new ArrayList<>();

    //METODOS HELPER PARA AÑADIR Y ELIMINAR POKEMON DE LA LISTA
    // En Entrenador
    public void addPokemon(Pokemon pokemon) {
        pokemon.setEntrenador(this);    // lado propietario: esto es lo que se guarda
        this.pokemon.add(pokemon);      // lado inverso: para que Java esté sincronizado
    }

    public void removePokemon(Pokemon pokemon) {
        this.pokemon.remove(pokemon);
        pokemon.setEntrenador(null);
    }
}
