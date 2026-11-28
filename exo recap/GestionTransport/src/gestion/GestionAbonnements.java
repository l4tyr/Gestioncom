package gestion;

import model.Abonnement;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GestionAbonnements {

    private List<Abonnement> abonnements;

    public GestionAbonnements() {
        abonnements = new ArrayList<>();
    }

    public void ajouterAbonnement(Abonnement ab) {

        if (rechercherParCode(ab.getCode()) != null) {
            throw new IllegalArgumentException("Ce code existe déjà");
        }

        abonnements.add(ab);
    }

    public Abonnement rechercherParCode(String code) {

        for (Abonnement ab : abonnements) {
            if (ab.getCode().equalsIgnoreCase(code)) {
                return ab;
            }
        }

        return null;
    }

    public List<Abonnement> rechercherParType(String type) {

        List<Abonnement> resultat = new ArrayList<>();

        for (Abonnement ab : abonnements) {
            if (ab.getType().equalsIgnoreCase(type)) {
                resultat.add(ab);
            }
        }

        return resultat;
    }

    public double calculerPrixMoyen() {

        if (abonnements.isEmpty()) {
            return 0;
        }

        double somme = 0;

        for (Abonnement ab : abonnements) {
            somme += ab.getPrix();
        }

        return somme / abonnements.size();
    }

    public List<Abonnement> trierParPrixAsc() {

        List<Abonnement> resultat = new ArrayList<>(abonnements);

        resultat.sort(Comparator.comparingDouble(Abonnement::getPrix));

        return resultat;
    }

    public List<Abonnement> getAbonnements() {
        return abonnements;
    }
}