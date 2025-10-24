//u07_methode
// auf7.1

import java.util.Scanner;

public class Start
{
	public static void main(String [] args)
	{
		Scanner scanner = new Scanner(System.in);

		System.out.println("Welche Zahl wollen Sie mit 3 potenzieren?");
		String valueX = scanner.nextLine();
		int x = Integer.parseInt(valueX);
		
		
		Rechner kubikZahl = new Rechner();		
	
		int q1;
		
		q1 = kubikZahl.hochDrei(x);

		System.out.println(q1);
	}


	public static class Rechner
	{
		public int hochDrei(int zahl)
		{
			int ergebnis;

			ergebnis = zahl * zahl * zahl;

			return ergebnis;
		}
	}
}

