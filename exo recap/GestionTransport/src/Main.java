import model.*;
import gestion.*;
import exceptions.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GestionAbonnements gestionAbonnements = new GestionAbonnements();
        GestionUsagers gestionUsagers = new GestionUsagers();

        GestionSouscriptions gestionSouscriptions =
                new GestionSouscriptions(gestionUsagers);

        int choix;

        do {

            System.out.println("\n===== GESTION TRANSPORT =====");
            System.out.println("1. Ajouter un abonnement");
            System.out.println("2. Ajouter un usager");
            System.out.println("3. Souscrire un abonnement");
            System.out.println("4. Afficher les abonnements d'un usager");
            System.out.println("5. Lister tous les usagers");
            System.out.println("6. Lister tous les abonnements");
            System.out.println("7. Rechercher abonnement par type");
            System.out.println("8. Calculer le prix moyen");
            System.out.println("9. Afficher le total des revenus");
            System.out.println("10. Trier les abonnements par prix");
            System.out.println("11. Rechercher un usager par nom");
            System.out.println("12. Lister les emails");
            System.out.println("13. Afficher le nombre total de souscriptions");
            System.out.println("0. Quitter");

            System.out.print("Votre choix : ");
            choix = sc.nextInt();
            sc.nextLine();

            try {

                switch (choix) {

                    case 1:

                        System.out.println("\n--- Ajouter un abonnement ---");

                        System.out.print("Code : ");
                        String code = sc.nextLine();

                        System.out.print("Prix : ");
                        double prix = sc.nextDouble();
                        sc.nextLine();

                        System.out.println("1. Mensuel");
                        System.out.println("2. Annuel");
                        System.out.println("3. Etudiant");

                        System.out.print("Type : ");
                        int type = sc.nextInt();
                        sc.nextLine();

                        Abonnement ab = null;

                        if (type == 1) {
                            ab = new AbonnementMensuel(code, prix);
                        } else if (type == 2) {
                            ab = new AbonnementAnnuel(code, prix);
                        } else if (type == 3) {

                            System.out.print("Durée en jours : ");
                            int duree = sc.nextInt();

                            System.out.print("Remise (%) : ");
                            double remise = sc.nextDouble();
                            sc.nextLine();

                            ab = new AbonnementEtudiant(
                                    code, prix, duree, remise);
                        } else {
                            System.out.println("Type invalide");
                            break;
                        }

                        gestionAbonnements.ajouterAbonnement(ab);

                        System.out.println("Abonnement ajouté avec succès");

                        break;

                    case 2:

                        System.out.println("\n--- Ajouter un usager ---");

                        System.out.print("Numéro ID : ");
                        String id = sc.nextLine();

                        System.out.print("Nom : ");
                        String nom = sc.nextLine();

                        System.out.print("Email : ");
                        String email = sc.nextLine();

                        System.out.print("Age : ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        Usager u = new Usager(id, nom, email, age);

                        gestionUsagers.ajouterUsager(u);

                        System.out.println("Usager ajouté avec succès");

                        break;

                    case 3:

                        System.out.println("\n--- Souscrire un abonnement ---");

                        System.out.print("ID de l'usager : ");
                        String idUsager = sc.nextLine();

                        System.out.print("Code de l'abonnement : ");
                        String codeAb = sc.nextLine();

                        Abonnement abonnement =
                                gestionAbonnements.rechercherParCode(codeAb);

                        if (abonnement == null) {
                            System.out.println("Abonnement introuvable");
                        } else {

                            gestionSouscriptions.souscrire(
                                    idUsager, abonnement);

                            System.out.println("Souscription effectuée");
                        }

                        break;

                    case 4:

                        System.out.print("ID de l'usager : ");
                        String idRecherche = sc.nextLine();

                        List<Abonnement> liste =
                                gestionSouscriptions.abonnementsUsager(
                                        idRecherche);

                        System.out.println("\n--- Ses abonnements ---");

                        if (liste.isEmpty()) {
                            System.out.println("Aucun abonnement");
                        } else {
                            for (Abonnement a : liste) {
                                System.out.println(a);
                            }
                        }

                        break;

                    case 5:

                        System.out.println("\n--- Liste des usagers ---");

                        for (Usager usager : gestionUsagers.getUsagers()) {
                            System.out.println(usager);
                        }

                        break;

                    case 6:

                        System.out.println("\n--- Liste des abonnements ---");

                        for (Abonnement a :
                                gestionAbonnements.getAbonnements()) {
                            System.out.println(a);
                        }

                        break;

                    case 7:

                        System.out.print("Type recherché : ");
                        String typeRecherche = sc.nextLine();

                        List<Abonnement> resultat =
                                gestionAbonnements.rechercherParType(
                                        typeRecherche);

                        for (Abonnement a : resultat) {
                            System.out.println(a);
                        }

                        if (resultat.isEmpty()) {
                            System.out.println("Aucun résultat");
                        }

                        break;

                    case 8:

                        System.out.println("Prix moyen : "
                                + gestionAbonnements.calculerPrixMoyen()
                                + " FCFA");

                        break;

                    case 9:

                        System.out.println("Revenus actuels : "
                                + gestionSouscriptions.totalRevenuActuel()
                                + " FCFA");

                        break;

                    case 10:

                        System.out.println("\n--- Abonnements triés ---");

                        List<Abonnement> tries =
                                gestionAbonnements.trierParPrixAsc();

                        for (Abonnement a : tries) {
                            System.out.println(a);
                        }

                        break;

                    case 11:

                        System.out.print("Nom recherché : ");
                        String mot = sc.nextLine();

                        List<Usager> usagers =
                                gestionUsagers.rechercherParNom(mot);

                        for (Usager us : usagers) {
                            System.out.println(us);
                        }

                        if (usagers.isEmpty()) {
                            System.out.println("Aucun usager trouvé");
                        }

                        break;

                    case 12:

                        System.out.println("\n--- Liste des emails ---");

                        for (String e : gestionUsagers.listerEmails()) {
                            System.out.println(e);
                        }

                        break;

                    case 13:

                        System.out.println("Nombre total de souscriptions : "
                                + gestionSouscriptions
                                .nombreTotalSouscriptions());

                        break;

                    case 0:

                        System.out.println("Au revoir !");

                        break;

                    default:

                        System.out.println("Choix invalide");
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Erreur : " + e.getMessage());

            } catch (UsagerInexistantException e) {

                System.out.println("Erreur : " + e.getMessage());

            } catch (AbonnementDejaSouscritException e) {

                System.out.println("Erreur : " + e.getMessage());

            } catch (LimiteAbonnementException e) {

                System.out.println("Erreur : " + e.getMessage());

            }

        } while (choix != 0);

        sc.close();
    }
}