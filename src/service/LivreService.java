package service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import entity.Livre;

public class LivreService {

    private List<Livre> collection = new ArrayList<>();

    private int compteur = 0;

    public String ajouterLivre(String titre, String auteur,
                                int annee, float prix) {
        int anneeActuelle = LocalDate.now().getYear();
        if (annee > anneeActuelle) {
            return "ERREUR : L'année de publication ne peut pas "
                 + "être dans le futur (année max : " + anneeActuelle + ").";
        }

        if (prix < 0) {
            return "ERREUR : Le prix doit être supérieur ou égal à zéro.";
        }

        int id = ++compteur;
        Livre livre = new Livre(id, titre, auteur, annee, prix);
        collection.add(livre);
        return "OK";
    }

    public List<Livre> getAllLivres() {
        return collection;
    }

    public List<Livre> getLivresPlusAnciens() {
        List<Livre> resultat = new ArrayList<>();

        if (collection.isEmpty()) {
            return resultat;
        }

        int anneeMin = collection.get(0).getAnneePublication();
        for (Livre l : collection) {
            if (l.getAnneePublication() < anneeMin) {
                anneeMin = l.getAnneePublication();
            }
        }
        for (Livre l : collection) {
            if (l.getAnneePublication() == anneeMin) {
                resultat.add(l);
            }
        }

        return resultat;
    }

    public float getValeurTotale() {
        if (collection.isEmpty()) {
            return 0;
        }

        float total = 0;
        for (Livre l : collection) {
            total += l.getPrix();
        }
        return total;
    }
}