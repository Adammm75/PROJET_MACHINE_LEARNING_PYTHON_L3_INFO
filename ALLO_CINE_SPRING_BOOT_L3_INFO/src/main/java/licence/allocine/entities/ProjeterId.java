package licence.allocine.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Getter
@Setter
@Embeddable
public class ProjeterId implements Serializable {
    private static final long serialVersionUID = 7802903888384218993L;
    @Column(name = "numCinema", nullable = false, length = 10)
    private String numCinema;

    @Column(name = "numFilm", nullable = false, length = 10)
    private String numFilm;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        ProjeterId entity = (ProjeterId) o;
        return Objects.equals(this.numCinema, entity.numCinema) &&
                Objects.equals(this.numFilm, entity.numFilm);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numCinema, numFilm);
    }

}