package dic03;
import java.util.ArrayList;
public class AttoriPreferiti {
	
	public ArrayList<String> attori;
	
	public AttoriPreferiti() {
	attori = new ArrayList<String>();
	
	}
	public void stampaLista() {
		for (int i = 0; i < attori.size(); i++) {
			System.out.println("* " + attori.get(i));
		}
	}
}
