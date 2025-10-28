// u07_methode
// auf7.3

import java.util.Scanner;

public class Start
{
	public static void main(String [] args)
	{
		Scanner scanner = new Scanner(System.in);

		System.out.println("Bitte geben Sie die Basis an: ");
		String stringBasis = scanner.nextLine();
		int basis = Integer.parseInt(stringBasis);

		System.out.println("Bitte geben Sie den Exponenten an: ");
		String stringExponenten = scanner.nextLine();
		int exponenten = Integer.parseInt(stringExponenten);
		
		
		Rechner potenz = new Rechner();		
	
		int q1;
		
		q1 = potenz.potenziere(basis, exponenten);

		System.out.println();
		System.out.println("Das ergibt : " + q1);
	}
}

