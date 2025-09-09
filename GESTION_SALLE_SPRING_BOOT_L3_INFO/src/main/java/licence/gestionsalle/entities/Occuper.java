package licence.gestionsalle.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "occuper", schema = "bddsalle")
public class Occuper {
    @EmbeddedId
    private OccuperId id;

    /*@MapsId("numManif")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numManif", nullable = false)
    private Manifestation numManif;

    @MapsId("numPlace")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numPlace", nullable = false, referencedColumnName = "idPlace")
    private Place numPlace;

    @MapsId("numSalle")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numSalle", nullable = false, referencedColumnName = "numSalle")
    private Place numSalle;*/

    @Column(name = "libre", nullable = false)
    private Integer libre;

    public OccuperId getId() {
        return id;
    }

    public void setId(OccuperId id) {
        this.id = id;
    }

   /* public Manifestation getNumManif() {
        return numManif;
    }

    public void setNumManif(Manifestation numManif) {
        this.numManif = numManif;
    }

    public Place getNumPlace() {
        return numPlace;
    }

    public void setNumPlace(Place numPlace) {
        this.numPlace = numPlace;
    }

    public Place getNumSalle() {
        return numSalle;
    }

    public void setNumSalle(Place numSalle) {
        this.numSalle = numSalle;
    }*/

    public Integer getLibre() {
        return libre;
    }

    public void setLibre(Integer libre) {
        this.libre = libre;
    }

}