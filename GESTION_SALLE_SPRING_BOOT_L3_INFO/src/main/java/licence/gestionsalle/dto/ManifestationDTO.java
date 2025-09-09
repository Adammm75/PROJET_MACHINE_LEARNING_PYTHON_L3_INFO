package licence.gestionsalle.dto;

import jakarta.persistence.*;
import licence.gestionsalle.entities.Salle;

import java.time.LocalDate;

public class ManifestationDTO
{
    private int id;

    private String nomManif;

    private LocalDate dateDebut;

    private LocalDate dateFin;

    private int idSalle;

    private String nomSalle;

    private int nbPlaces;

    public ManifestationDTO(int id, String nomManif, LocalDate dateDebut, LocalDate dateFin, int idSalle, String nomSalle, int nbPlaces) {
        this.id = id;
        this.nomManif = nomManif;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.idSalle = idSalle;
        this.nomSalle = nomSalle;
        this.nbPlaces = nbPlaces;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public int getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(int idSalle) {
        this.idSalle = idSalle;
    }

    public String getNomSalle() {
        return nomSalle;
    }

    public void setNomSalle(String nomSalle) {
        this.nomSalle = nomSalle;
    }

    public int getNbPlaces() {
        return nbPlaces;
    }

    public void setNbPlaces(int nbPlaces) {
        this.nbPlaces = nbPlaces;
    }
}
