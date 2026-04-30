package HashMap;
import java.util.HashMap;
public class GestionNotes {
    public static void main(String[] args) {
    	HashMap<String, Double> notes = new HashMap<>();
        notes.put("sara", 18.0);
        notes.put("amine", 15.5);
        notes.put("assil", 14.0);
        notes.put("lin", 14.0);
        System.out.println("Toutes les notes :");
        for (String nom : notes.keySet())
            System.out.println(nom + " : " + notes.get(nom));
        System.out.println("\nNote de sara : " + notes.get("sara"));
        notes.put("amine", 14.0);
        notes.remove("assil");
        System.out.println("\nAprès modification :");
        for (String nom : notes.keySet())
            System.out.println(nom + " : " + notes.get(nom));
        double somme = 0;
        for (double note : notes.values())
            somme += note;
        double moyenne = somme / notes.size();
        System.out.println("\nMoyenne générale : " + moyenne);
    }
}
