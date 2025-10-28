// u07_methode
// auf7.7

public class Auto
{
	private String autoNummer;
	private int		kmStand;

	//SET und GET fuer AUTONUMMER
	public void setAutoNummer(String autoNummer)
	{
		this.autoNummer = autoNummer;
	}

	public String getAutoNummer()
	{
		return this.autoNummer;
	}
	/////////////////////////////////////////////

	public int getKmStand()
	{
		return this.kmStand;
	}
	/////////////////////////////////////////////

	public int aktualisiereKmStand(int gefahreneKm)
	{
		this.kmStand = this.kmStand + gefahreneKm;
		return kmStand;
	}
}
