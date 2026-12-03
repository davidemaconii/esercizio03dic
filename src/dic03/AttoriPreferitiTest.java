package dic03;

public class AttoriPreferitiTest {

	public static void main(String[] args) {
		AttoriPreferiti mieiAttori = new AttoriPreferiti();
		mieiAttori.attori.add("Leonardo DiCaprio");
		mieiAttori.attori.add("Brad Pitt");
		mieiAttori.attori.add("Jhonny Depp");
		mieiAttori.attori.add("Tom Cruise");
		mieiAttori.stampaLista();
		
		System.out.println();
		
		mieiAttori.attori.remove(1);
		mieiAttori.stampaLista();
		
		System.out.println();
		
		mieiAttori.attori.add(3, "Brad Pitt");
		mieiAttori.stampaLista();
		
		
	}

}
