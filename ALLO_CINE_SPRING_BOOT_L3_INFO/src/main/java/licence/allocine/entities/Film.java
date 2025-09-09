package licence.allocine.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "film")
public class Film {
    @Id
    @Column(name = "codeFilm", nullable = false, length = 10)
    private String codeFilm;

    @Column(name = "nomFilm", nullable = false, length = 100)
    private String nomFilm;

    @Column(name = "imageFilm", nullable = false, length = 150)
    private String imageFilm;

    @Column(name = "genreFilm", nullable = false, length = 50)
    private String genreFilm;

    @Column(name = "nbVotes", nullable = false)
    private Integer nbVotes;

    @Column(name = "totalVotes", nullable = false)
    private Float totalVotes;

}