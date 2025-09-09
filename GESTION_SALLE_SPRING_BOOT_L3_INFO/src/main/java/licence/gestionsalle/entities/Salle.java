package licence.gestionsalle.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "salle", schema = "bddsalle")
public class Salle {
    @Id
    @Column(name = "idSalle", nullable = false)
    private Integer id;

    @Column(name = "nomSalle", nullable = false)
    private String nomSalle;

    @Column(name = "nbPlaces", nullable = false)
    private Integer nbPlaces;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomSalle() {
        return nomSalle;
    }

    public void setNomSalle(String nomSalle) {
        this.nomSalle = nomSalle;
    }

    public Integer getNbPlaces() {
        return nbPlaces;
    }

    public void setNbPlaces(Integer nbPlaces) {
        this.nbPlaces = nbPlaces;
    }

}