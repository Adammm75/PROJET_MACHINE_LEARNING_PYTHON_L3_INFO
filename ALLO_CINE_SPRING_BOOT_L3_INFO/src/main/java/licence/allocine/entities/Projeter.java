package licence.allocine.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "projeter")
public class Projeter {
    @EmbeddedId
    private ProjeterId id;

    @MapsId("numCinema")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numCinema", nullable = false)
    private Cinema numCinema;

    @MapsId("numFilm")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numFilm", nullable = false)
    private Film numFilm;

}