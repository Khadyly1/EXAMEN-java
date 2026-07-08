package view;

import java.util.List;
import java.util.Scanner;
import entity.Livre;
import service.LivreService;

public class MainView {

    private LivreService service = new LivreService();
    private Scanner      scanner = new Scanner(System.in);

    public int afficherMenu() {
        
        System.out.println("        BIBLIOTHÈQUE                ");
        System.out.println("   Que souhaitez-vous faire ?       ");
        System.out.println(" 1. Ajouter un livre                ");
        System.out.println(" 2. Afficher tous les livres        ");
        System.out.println(" 3. Afficher le(s) livre(s)         ");
        System.out.println("     le(s) plus ancien(s)           ");
        System.out.println(" 4. Afficher la valeur totale       ");
        System.out.println("    de la collection                ");
        System.out.println(" 5. Quitter                         ");
        System.out.print("Votre choix : ");
        return Integer.parseInt(scanner.nextLine().trim());
    }
    public void ajouterLivre() {
        System.out.println("\n── Ajouter un Livre ──");

        System.out.print("Titre : ");
        String titre = scanner.nextLine().trim();

        System.out.print("Auteur : ");
        String auteur = scanner.nextLine().trim();

        System.out.print("Année de publication : ");
        int annee = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Prix (€) : ");
        float prix = float.parseFloat(scanner.nextLine().trim());

        
        String resultat = service.ajouterLivre(titre, auteur, annee, prix);

        if (resultat.equals("OK")) {
            System.out.println(" Livre ajouté avec succès !");
        } else {
            System.out.println(resultat);
        }
    }
    public void afficherLivres() {
        System.out.println("\n── Liste des Livres ──");

        List<Livre> livres = service.getAllLivres();

        if (livres.isEmpty()) {
            System.out.println("La bibliothèque est actuellement vide.");
        } else {
            System.out.println(
                String.format("%-5s %-30s %-20s %-6s %-8s",
                "ID", "Titre", "Auteur", "Année", "Prix(€)")
            );
            System.out.println("-".repeat(75));
            for (Livre l : livres) {
                System.out.println(
                    String.format("%-5d %-30s %-20s %-6d %-8.2f",
                    l.getId(),
                    l.getTitre(),
                    l.getAuteur(),
                    l.getAnneePublication(),
                    l.getPrix())
                );
            }
        }
    }
    public void afficherLivresPlusAnciens() {
        System.out.println("\n── Livre(s) le(s) plus ancien(s) ──");

        List<Livre> anciens = service.getLivresPlusAnciens();

        if (anciens.isEmpty()) {
            System.out.println("La bibliothèque est actuellement vide.");
        } else {
            System.out.println(
                "Année de publication la plus ancienne : "
                + anciens.get(0).getAnneePublication()
            );
            System.out.println("-".repeat(75));
            for (Livre l : anciens) {
                System.out.println(l);
            }
        }
    }

    public void afficherValeurTotale() {
        System.out.println("\n── Valeur Totale de la Collection ──");

        float total = service.getValeurTotale();

        System.out.printf("Valeur totale : %.2f €%n", total);
    }
}