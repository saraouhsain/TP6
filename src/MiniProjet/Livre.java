package MiniProjet;

class Livre {
   public String isbn;
   public String titre;
   public String auteur;
   public  int annee;
    public Livre(String isbn, String titre, String auteur, int annee) {
        this.isbn = isbn;
        this.titre = titre;
        this.auteur = auteur;
        this.annee = annee;
    }
    public String toString() {
        return " ISBN : "+isbn + ", Titre : "+titre + ", "
        		+ "L'auteur :"+auteur + " ,"
        				+ " l'annee :" + annee;
    }
}