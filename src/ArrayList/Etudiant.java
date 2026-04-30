package ArrayList;
public class Etudiant implements Comparable<Etudiant> {
	private String id ;
	private String nom ;
	private double moyenne ;
	public Etudiant(String id , String nom, double moyenne) {
		this.setId(id) ;
		this.nom = nom ;
		this.moyenne = moyenne ;
	}
	public void afficher() {
		System.out.println("ID : "+ getId()+" Nom : "+ nom+ " Moyenne : "+ moyenne);
	}
	public String getNom() {
		return nom ;
	}
	public String getId() {
		return id;
	}
	public double getMoyenne() {
		return moyenne ;
	}
	public void setId(String id) {
		this.id = id;
	}
	public int compareTo(Etudiant x) {
	        return Double.compare(this.moyenne, x.moyenne);
	    }
}
