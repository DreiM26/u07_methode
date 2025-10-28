// u07_methode
// auf7.4

public class Fundsache
{
	private String bezeichnung;
	private String fundort;
	private int 	wert;

	// SET	
	public void setBezeichnung(String fundBezeichnung)
	{
		bezeichnung = fundBezeichnung;
	}

	public void setFundort(String fundFundort)
	{
		fundort = fundFundort;
	}

	public void setWert(int fundWert)
	{
		wert = fundWert;
	}

	// GET
	public String getBezeichnung()
	{
		return bezeichnung;
	}

	public String getFundort()
	{
		return fundort;
	}

	public int getWert()
	{
		return wert;
	}
}
