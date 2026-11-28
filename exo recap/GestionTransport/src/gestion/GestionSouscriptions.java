package gestion;

import model.Abonnement;
import model.AbonnementEtudiant;
import model.Usager;
import exceptions.UsagerInexistantException;
import exceptions.AbonnementDejaSouscritException;
import exceptions.LimiteAbonnementException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GestionSouscriptions {

    private HashMap<String, List<Abonnement>> souscriptions;
    private GestionUsagers gestionUsagers;

    public GestionSouscriptions(GestionUsagers gestionUsagers) {
        this.souscriptions = new HashMap<>();
        this.gestionUsagers = gestionUsagers;
    }

    public void souscrire(String idUsager, Abonnement ab)
            throws UsagerInexistantException,
            AbonnementDejaSouscritException,
            LimiteAbonnementException {

        Usager u = gestionUsagers.rechercher(idUsager);

        if (u == null) {
            throw new UsagerInexistantException("Usager inexistant");
        }

        if (!souscriptions.containsKey(idUsager)) {
            souscriptions.put(idUsager, new ArrayList<>());
        }

        List<Abonnement> liste = souscriptions.get(idUsager);

        if (liste.size() >= 5) {
            throw new LimiteAbonnementException(
                    "L'usager ne peut pas avoir plus de 5 abonnements");
        }

        for (Abonnement abonnement : liste) {
            if (abonnement.getCode().equalsIgnoreCase(ab.getCode())) {
                throw new AbonnementDejaSouscritException(
                        "Cet abonnement est déjà souscrit par cet usager");
            }
        }

        liste.add(ab);
    }

    public List<Abonnement> abonnementsUsager(String idUsager)
            throws UsagerInexistantException {

        if (gestionUsagers.rechercher(idUsager) == null) {
            throw new UsagerInexistantException("Usager inexistant");
        }

        if (!souscriptions.containsKey(idUsager)) {
            return new ArrayList<>();
        }

        return souscriptions.get(idUsager);
    }

    public int nombreTotalSouscriptions() {

        int total = 0;

        for (List<Abonnement> liste : souscriptions.values()) {
            total += liste.size();
        }

        return total;
    }

    public double totalRevenuActuel() {

        double total = 0;

        for (List<Abonnement> liste : souscriptions.values()) {
            for (Abonnement ab : liste) {

                if (ab instanceof AbonnementEtudiant) {
                    total += ((AbonnementEtudiant) ab).calculerPrixFinal();
                } else {
                    total += ab.getPrix();
                }
            }
        }

        return total;
    }
}