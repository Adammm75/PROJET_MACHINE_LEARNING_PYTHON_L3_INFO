package licence.gestionsalle.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "place", schema = "bddsalle")
public class Place {
    @EmbeddedId
    private PlaceId id;

    @MapsId("numSalle")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numSalle", nullable = false)
    private Salle numSalle;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numTarif", nullable = false)
    private Tarif numTarif;

    public PlaceId getId() {
        return id;
    }

    public void setId(PlaceId id) {
        this.id = id;
    }

    public Salle getNumSalle() {
        return numSalle;
    }

    public void setNumSalle(Salle numSalle) {
        this.numSalle = numSalle;
    }

    public Tarif getNumTarif() {
        return numTarif;
    }

    public void setNumTarif(Tarif numTarif) {
        this.numTarif = numTarif;
    }

}