package pogoda;

import java.util.List;
import java.util.Scanner;

public class PobierzMiasta {

	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in);
			PobieraczkaPogody pobieraczka = new PobieraczkaPogody()) {
			
			while(true) {
				System.out.print("Podaj nazwę miasta: ");
				String miasto = sc.nextLine();
				if(miasto.isEmpty()) break;
				List<Lokalizacja> lokalizacje = pobieraczka.szukajLokalizacji(miasto);
				System.out.println("Znalezione lokalizacje (" + lokalizacje.size() + ")");
				for(Lokalizacja l : lokalizacje) {
					System.out.println(l);
				}
				System.out.println();
			}
			
		}
	}

}
