package MiniProjet;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
public class Bibliotheque {
    public static void main(String[] args) {
        ArrayList<Livre> livres = new ArrayList<>();
        livres.add(new Livre("111", "Java", "Auteur1", 2020));
        livres.add(new Livre("222", "Python", "Auteur2", 2021));
        livres.add(new Livre("333", "C++", "Auteur3", 2019));
        HashSet<String> categories = new HashSet<>();
        categories.add("Informatique");
        categories.add("Science");
        categories.add("Education");
        HashMap<String, Livre> emprunts = new HashMap<>();
        emprunts.put("Sara", livres.get(0));
        emprunts.put("Ali", livres.get(1));
        System.out.println("Recherche livre Java :");
        for (Livre l : livres)
            if (l.titre.equals("Java"))
                System.out.println(l);
        for (int i = 0; i < livres.size(); i++)
            if (livres.get(i).isbn.equals("222"))
                livres.remove(i);
        System.out.println("\n les livres disponibles :");
        for (Livre l : livres)
            System.out.println(l);
    }
}