package licence.gestionsalle.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tarif", schema = "bddsalle")
public class Tarif {
    @Id
    @Column(name = "idTarif", nullable = false)
    private String idTarif;

    @Column(name = "nomTarif", nullable = false)
    private String nomTarif;

    @Column(name = "prix", nullable = false)
    private Double prix;

    public String getIdTarif() {
        return idTarif;
    }

    public void setIdTarif(String idTarif) {
        this.idTarif = idTarif;
    }

    public String getNomTarif() {
        return nomTarif;
    }

    public void setNomTarif(String nomTarif) {
        this.nomTarif = nomTarif;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

}