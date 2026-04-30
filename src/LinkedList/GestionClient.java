package LinkedList;
import java.util.LinkedList;
public class GestionClient {
	 public static void main(String[] args) {
	        LinkedList<Client> file = new LinkedList<>();
	        file.add(new Client(1, "ahmed"));
	        file.add(new Client(2, "salma"));
	        file.add(new Client(3, "omar"));
	        System.out.println(" la file  :");
	        for (Client c : file)
	            System.out.println(c);
	        file.removeFirst();
	        file.addLast(new Client(4, "lina"));
	        System.out.println("Client en tête : " + file.getFirst());
	        System.out.println("File après service :");
	        for (Client c : file)
	            System.out.println(c);
	 }
}
