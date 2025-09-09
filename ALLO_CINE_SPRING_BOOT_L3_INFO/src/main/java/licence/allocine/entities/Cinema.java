package licence.allocine.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "cinema")
public class Cinema {
    @Id
    @Column(name = "codeCine", nullable = false, length = 10)
    private String codeCine;

    @Column(name = "nomCine", nullable = false, length = 30)
    private String nomCine;

    @Column(name = "adresseCine", nullable = false, length = 50)
    private String adresseCine;

    @Column(name = "codePostalCine", nullable = false, length = 5)
    private String codePostalCine;

    @Column(name = "villeCine", nullable = false, length = 20)
    private String villeCine;

    @Column(name = "latitudeCine", nullable = false)
    private Float latitudeCine;

    @Column(name = "longitudeCine", nullable = false)
    private Float longitudeCine;

    @Column(name = "imageCine", nullable = false, length = 100)
    private String imageCine;

    @ManyToMany
    @JoinTable(name = "projeter",
            joinColumns = @JoinColumn(name = "numCinema"),
            inverseJoinColumns = @JoinColumn(name = "numFilm"))
    private Set<Film> films = new LinkedHashSet<>();

}