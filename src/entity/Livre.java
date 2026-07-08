package entity;

public class Livre {

    private int    id;
    private String titre;
    private String auteur;
    private int    anneePublication;
    private float prix;

    public Livre(int id, String titre, String auteur,
                 int anneePublication, float prix) {
        this.id               = id;
        this.titre            = titre;
        this.auteur           = auteur;
        this.anneePublication = anneePublication;
        this.prix             = prix;
    }

    public int    getId()               
      { return id; }
    public String getTitre()            
      { return titre; }
    public String getAuteur()          
      { return auteur; }
    public int    getAnneePublication()
      { return anneePublication; }
    public float getPrix()             
      { return prix; }

    public void setId(int id)                         
     { this.id = id; }
    public void setTitre(String titre)                
     { this.titre = titre; }
    public void setAuteur(String auteur)              
     { this.auteur = auteur; }
    public void setAnneePublication(int annee)       
     { this.anneePublication = annee; }
    public void setPrix(float prix)                 
     { this.prix = prix; }

    @Override
    public String toString() {
        return "Id="               + id
             + ", Titre="          + titre
             + ", Auteur="         + auteur
             + ", Année="          + anneePublication
             + ", Prix="           + prix + " €";
    }
}