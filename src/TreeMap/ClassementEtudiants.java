package TreeMap;
import java.util.TreeMap;

public class ClassementEtudiants {
    public static void main(String[] args) {
        TreeMap<Integer, String> etudiants = new TreeMap<>();
        etudiants.put(101, "Sara");
        etudiants.put(95, "Ali");
        etudiants.put(150, "Nora");
        etudiants.put(120, "Lina");
        etudiants.put(80, "Yassine");
        System.out.println("Liste triée automatiquement :");
        for (Integer id : etudiants.keySet())
            System.out.println(id + " : " + etudiants.get(id));
        System.out.println("\nPremier : " + etudiants.firstEntry());
        System.out.println("Dernier : " + etudiants.lastEntry());

        System.out.println("\nÉtudiants avec numéro > 100 :");
        for (Integer id : etudiants.tailMap(101).keySet())
            System.out.println(id + " : " + etudiants.get(id));
    }
}
