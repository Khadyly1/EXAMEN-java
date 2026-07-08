import view.MainView;

public class App {
    public static void main(String[] args) {
        MainView vue = new MainView();
        int choix;

        do {
            choix = vue.afficherMenu();
            switch (choix) {

                
                case 1:
                    vue.ajouterLivre();
                    break;
 
                case 2:
                    vue.afficherLivres();
                    break;

                case 3:
                    vue.afficherLivresPlusAnciens();
                    break;

                case 4:
                    vue.afficherValeurTotale();
                    break;
   
                case 5:
                    System.out.println("Au revoir ! ");
                    break;

                default:
                    System.out.println(
                        "Choix invalide. Veuillez réessayer."
                    );
            }

        } while (choix != 5);
    }
}