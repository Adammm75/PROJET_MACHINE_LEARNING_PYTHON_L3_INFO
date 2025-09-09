package licence.gestionsalle.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.Hibernate;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PlaceId implements Serializable {
    private static final long serialVersionUID = 2169634212385854112L;
    @Column(name = "idPlace", nullable = false)
    private Integer idPlace;

    @Column(name = "numSalle", nullable = false)
    private Integer numSalle;

    public Integer getIdPlace() {
        return idPlace;
    }

    public void setIdPlace(Integer idPlace) {
        this.idPlace = idPlace;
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
        PlaceId entity = (PlaceId) o;
        return Objects.equals(this.idPlace, entity.idPlace) &&
                Objects.equals(this.numSalle, entity.numSalle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idPlace, numSalle);
    }

}