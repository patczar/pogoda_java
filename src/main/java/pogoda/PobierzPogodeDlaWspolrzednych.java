package pogoda;

import java.util.Optional;
import java.util.Scanner;

public class PobierzPogodeDlaWspolrzednych {

	public static void main(String[] args) {
		try(Scanner sc = new Scanner(System.in);
			PobieraczkaPogody pobieraczka = new PobieraczkaPogody()) {

			System.out.print("Podaj długość geograficzną (od -180 do 180): ");
			double longitude = sc.nextDouble();
			System.out.print("Podaj szerokość geograficzną (od -90 do 90): ");
			double latitude = sc.nextDouble();
			
			Optional<Pogoda> pogoda = pobieraczka.pobierzAktualnaPogode(latitude, longitude);
			if(pogoda.isPresent()) {
				System.out.println(pogoda.get());
			} else {
				System.out.println("Nie ma wyniku");
			}
		}
	}

}
