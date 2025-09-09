package licence.gestionticket.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "etats")
public class Etat {
    @Id
    @Column(name = "idEtat", nullable = false)
    private Integer id;

    @Column(name = "nomEtat", nullable = false, length = 50)
    private String nomEtat;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomEtat() {
        return nomEtat;
    }

    public void setNomEtat(String nomEtat) {
        this.nomEtat = nomEtat;
    }

}