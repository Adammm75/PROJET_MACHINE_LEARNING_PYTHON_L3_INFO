package licence.allocine.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "acteur")
public class Acteur {
    @Id
    @Column(name = "codeActeur", nullable = false, length = 10)
    private String codeActeur;

    @Column(name = "nomActeur", nullable = false, length = 50)
    private String nomActeur;

    @Column(name = "imageActeur", nullable = false, length = 100)
    private String imageActeur;

    @ManyToMany
    @JoinTable(name = "jouer",
            joinColumns = @JoinColumn(name = "numActeur"),
            inverseJoinColumns = @JoinColumn(name = "numFilm"))
    private Set<Film> films = new LinkedHashSet<>();

}