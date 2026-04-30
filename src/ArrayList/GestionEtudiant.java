package ArrayList;
import java.util.*;
public class GestionEtudiant {
	 static ArrayList<Etudiant> e = new ArrayList<>();
	public static void main (String[] args) {
	    e.add(new Etudiant("E1", "Sara", 15));
        e.add(new Etudiant("E2", "Ali", 12));
        e.add(new Etudiant("E3", "Nora", 18));
        e.add(new Etudiant("E4", "Yassine", 10));
        e.add(new Etudiant("E5", "Lina", 14));
        for (Etudiant etu : e)
            etu.afficher();
	    for (Etudiant etu : e)
            if (etu.getNom().equals("Sara")) {
               System.out.println("L'etudiant trouvé par son nom  : ");
	           etu.afficher();
	           }
	    for (int i = 0; i < e.size(); i++)
            if (e.get(i).getId().equals("E2"))
                e.remove(i);
	 // trier les etudiants par moyenne croissante 
	    Collections.sort(e);

	    System.out.println("Liste triée :");

	    for (Etudiant n : e)
	        n.afficher();
	    Etudiant max = e.get(0);
        for (Etudiant etu : e)
        	   if (etu.getMoyenne() > max.getMoyenne())
        		max = etu;

        System.out.println("l'etudiant avec  meilleure moyenne est : ");
        max.afficher();
	    
		
	}
}
