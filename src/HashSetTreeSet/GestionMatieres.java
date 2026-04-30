package HashSetTreeSet;
import java.util.HashSet;
import java.util.TreeSet;
public class GestionMatieres {
	    public static void main(String[] args) {
	        HashSet<String> mat = new HashSet<>();
	        mat.add("Java");
	        mat.add("Math");
	        mat.add("Reseau");
	        mat.add("Java"); 
	        for (String m : mat)
	            System.out.println(m);
	        TreeSet<String> triees = new TreeSet<>(mat);
	        System.out.println("TreeSet avec  tri alphabétique :");
	        for (String m : triees)
	            System.out.println(m);
	    }
}

