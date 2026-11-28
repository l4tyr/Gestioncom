package model;

public abstract class Abonnement {

    private String code;
    private double prix;
    private int dureeJours;

    public Abonnement(String code, double prix, int dureeJours) {
        setCode(code);
        setPrix(prix);
        setDureeJours(dureeJours);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("Le code ne peut pas être vide");
        }
        this.code = code;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        if (prix <= 0) {
            throw new IllegalArgumentException("Le prix doit être positif");
        }
        this.prix = prix;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public void setDureeJours(int dureeJours) {
        if (dureeJours < 7) {
            throw new IllegalArgumentException("La durée doit être d'au moins 7 jours");
        }
        this.dureeJours = dureeJours;
    }

    public abstract String getType();

    @Override
    public String toString() {
        return "Code : " + code
                + " | Type : " + getType()
                + " | Prix : " + prix
                + " FCFA"
                + " | Durée : " + dureeJours + " jours";
    }
}