// u07_methode
// auf7.7

public class Autoverleih
{
	public static void main(String [] args)
	{
		Auto auto1 = new Auto();
		Auto auto2 = new Auto();

		auto1.setAutoNummer("HH2626");
		auto2.setAutoNummer("HH2016");

		int gefahreneKm = 381;	
		int aktKmStand = auto1.aktualisiereKmStand(gefahreneKm);
		System.out.println("AutoNummer 1: " + auto1.getAutoNummer() + "  Aktualisierte Km Stand: " + aktKmStand);

		gefahreneKm = 433;
		aktKmStand = auto1.aktualisiereKmStand(gefahreneKm);
		System.out.println("AutoNummer 1: " + auto1.getAutoNummer() + "  Aktualisierte Km Stand: " + aktKmStand);

		gefahreneKm = 186;
		aktKmStand = auto1.aktualisiereKmStand(gefahreneKm);
		System.out.println("AutoNummer 1: " + auto1.getAutoNummer() + "  Aktualisierte Km Stand: " + aktKmStand);

	}
}
