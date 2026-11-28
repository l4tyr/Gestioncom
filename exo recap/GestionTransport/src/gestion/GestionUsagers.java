package gestion;

import model.Usager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GestionUsagers {

    private List<Usager> usagers;

    public GestionUsagers() {
        usagers = new ArrayList<>();
    }

    public void ajouterUsager(Usager u) {

        if (rechercher(u.getNumeroId()) != null) {
            throw new IllegalArgumentException("Cet ID existe déjà");
        }

        usagers.add(u);
    }

    public Usager rechercher(String id) {

        for (Usager u : usagers) {
            if (u.getNumeroId().equalsIgnoreCase(id)) {
                return u;
            }
        }

        return null;
    }

    public List<Usager> rechercherParNom(String mot) {

        List<Usager> resultat = new ArrayList<>();

        for (Usager u : usagers) {
            if (u.getNom().toLowerCase().contains(mot.toLowerCase())) {
                resultat.add(u);
            }
        }

        return resultat;
    }

    public Set<String> listerEmails() {

        Set<String> emails = new HashSet<>();

        for (Usager u : usagers) {
            emails.add(u.getEmail());
        }

        return emails;
    }

    public List<Usager> getUsagers() {
        return usagers;
    }
}