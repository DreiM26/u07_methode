// u07_methode
// auf7.5

public class Fundbuero
{
	public static void main(String [] args)
	{
		Fundsache fundsache1 = new Fundsache();
		Fundsache fundsache2 = new Fundsache();
		Fundsache fundsache3 = new Fundsache();

		String fundsache1_name = "Geldboerse"; 
		String fundsache2_name = "Handy";
		String fundsache3_name = "Hund";

		//fundsache 1 = Geldbörse
		fundsache1.setBezeichnung("Schwarze Geldbörse mit Metallica-Logo");
		fundsache1.setFundort("Bar Rock-Antenne, Reeperbahn, Hamburg");
		fundsache1.setWert(3120);

		//fundsache 2 = Handy
		fundsache2.setBezeichnung("Nokia 3310 (sehr alt)");
		fundsache2.setFundort("Toillete Oktoberfest Barmbek Hamburg");
		fundsache2.setWert(11500);

		//fundsache 3 = Hund
		fundsache3.setBezeichnung("Mischlingshund mit weißen und braunen Flecken. Name: Titin");
		fundsache3.setFundort("Stadtpark Grillbereich Hamburg");
		fundsache3.setWert(5250);

		if (fundsache1.getWert() > fundsache2.getWert() && fundsache1.getWert() > fundsache3.getWert())
		{
			System.out.println();
			System.out.println("-----------------------------------------------");
			System.out.println("Fundsache 1 : " + fundsache1_name);
			System.out.println("-----------------------------------------------");
			System.out.println("Bezeichnung : " + fundsache1.getBezeichnung());
			System.out.println("Fundort     : " + fundsache1.getFundort());
			System.out.println("Wert        : " + fundsache1.getWert() + " Euro");
			System.out.println("-----------------------------------------------");		
		}

		if (fundsache2.getWert() > fundsache1.getWert() && fundsache2.getWert() > fundsache3.getWert())
		{
			System.out.println();
			System.out.println("-----------------------------------------------");
			System.out.println("Fundsache 2 : " + fundsache2_name);
			System.out.println("-----------------------------------------------");
			System.out.println("Bezeichnung : " + fundsache2.getBezeichnung());
			System.out.println("Fundort     : " + fundsache2.getFundort());
			System.out.println("Wert        : " + fundsache2.getWert() + " Euro");
			System.out.println("-----------------------------------------------");
		}
		
		if (fundsache3.getWert() > fundsache1.getWert() && fundsache3.getWert() > fundsache2.getWert())
		{
			System.out.println("-----------------------------------------------");
			System.out.println("Fundsache 3 : " + fundsache3_name);
			System.out.println("-----------------------------------------------");
			System.out.println("Bezeichnung : " + fundsache3.getBezeichnung());
			System.out.println("Fundort     : " + fundsache3.getFundort());
			System.out.println("Wert        : " + fundsache3.getWert() + " Euro");
			System.out.println("-----------------------------------------------");
			System.out.println();
		}
	}
}
