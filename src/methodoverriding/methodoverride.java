package methodoverriding;


class bank
{
	double roi()
	{
		return 0;
	}
}

class ICICI extends bank
	{
		double roi()
		{
			return 10.5;
		}
	}
	
class SBI extends bank
	{
		double roi()
		{
			return 8.5;
		}
	}
	


public class methodoverride {

	public static void main(String[] args) 
	{
		bank bk=new bank();
		System.out.println(bk.roi());
		ICICI ic= new ICICI();
		System.out.println(ic.roi());
		SBI sb= new SBI();
		System.out.println(sb.roi());
		
		
	}

}
