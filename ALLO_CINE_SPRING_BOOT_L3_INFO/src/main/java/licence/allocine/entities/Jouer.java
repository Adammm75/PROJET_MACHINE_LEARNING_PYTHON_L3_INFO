package licence.allocine.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "jouer")
public class Jouer {
    @EmbeddedId
    private JouerId id;

    @MapsId("numFilm")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numFilm", nullable = false)
    private Film numFilm;

    @MapsId("numActeur")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numActeur", nullable = false)
    private Acteur numActeur;

}