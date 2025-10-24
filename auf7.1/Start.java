//u07_methode
// auf7.1

public class Start
{
	public static void main(String [] args)
	{
		Rechner kubikZahl = new Rechner();		
	
		int x = 9;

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

