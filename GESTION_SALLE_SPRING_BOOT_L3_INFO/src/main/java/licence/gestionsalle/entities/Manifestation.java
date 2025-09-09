package licence.gestionsalle.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "manifestation", schema = "bddsalle")
public class Manifestation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idManif", nullable = false)
    private Integer id;

    @Column(name = "nomManif", nullable = false)
    private String nomManif;

    @Column(name = "dateDebut", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "dateFin", nullable = false)
    private LocalDate dateFin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "numSalle", nullable = false)
    @JsonIgnore
    private Salle numSalle;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomManif() {
        return nomManif;
    }

    public void setNomManif(String nomManif) {
        this.nomManif = nomManif;
    }

    public LocalDate getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(LocalDate dateDebut) {
        this.dateDebut = dateDebut;
    }

    public LocalDate getDateFin() {
        return dateFin;
    }

    public void setDateFin(LocalDate dateFin) {
        this.dateFin = dateFin;
    }

    public Salle getNumSalle() {
        return numSalle;
    }

    public void setNumSalle(Salle numSalle) {
        this.numSalle = numSalle;
    }

}