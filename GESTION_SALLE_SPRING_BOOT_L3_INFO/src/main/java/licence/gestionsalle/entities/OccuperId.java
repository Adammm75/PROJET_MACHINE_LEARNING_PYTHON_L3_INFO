package licence.gestionsalle.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class OccuperId implements Serializable {
    private static final long serialVersionUID = -7066380163076352264L;
    @Column(name = "numManif", nullable = false)
    private Integer numManif;

    @Column(name = "numPlace", nullable = false)
    private Integer numPlace;

    @Column(name = "numSalle", nullable = false)
    private Integer numSalle;

    public Integer getNumManif() {
        return numManif;
    }

    public void setNumManif(Integer numManif) {
        this.numManif = numManif;
    }

    public Integer getNumPlace() {
        return numPlace;
    }

    public void setNumPlace(Integer numPlace) {
        this.numPlace = numPlace;
    }

    public Integer getNumSalle() {
        return numSalle;
    }

    public void setNumSalle(Integer numSalle) {
        this.numSalle = numSalle;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        OccuperId entity = (OccuperId) o;
        return Objects.equals(this.numManif, entity.numManif) &&
                Objects.equals(this.numPlace, entity.numPlace) &&
                Objects.equals(this.numSalle, entity.numSalle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numManif, numPlace, numSalle);
    }

}