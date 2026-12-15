package es.daw.ligapokemonapi.entity;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Audited;

@Entity
@Audited.Table(name = "rol")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
//  SE MONTARAN LOS ROLES EN UN SET
@EqualsAndHashCode(onlyExplicitlyIncluded = true) // con la clave natural, nombre, que es única
public class Rol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @EqualsAndHashCode.Include
    @Column(nullable = false, unique = true, length = 20)
    private String nombre;
}
