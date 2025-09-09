package licence.gestionsalle.dto;

public class PlaceDTO
{
    private int numPlace;
    private int libre;
    private double tarif;

    public PlaceDTO(int numPlace, int libre, double tarif) {
        this.numPlace = numPlace;
        this.libre = libre;
        this.tarif = tarif;
    }

    public int getNumPlace() {
        return numPlace;
    }

    public void setNumPlace(int numPlace) {
        this.numPlace = numPlace;
    }

    public int getLibre() {
        return libre;
    }

    public void setLibre(int libre) {
        this.libre = libre;
    }

    public double getTarif() {
        return tarif;
    }

    public void setTarif(double tarif) {
        this.tarif = tarif;
    }
}
