package day5;

public class countofevenandoddnumbers {

	public static void main(String[] args) 
	{
		
		int num=12345699;
		int evennum=0;
		int oddnum=0;
		while(num!=0)
		{
			int remainder=num%10;
			if(remainder%2==0)
			{
				evennum++;
			}
			else
			{
				oddnum++;
			}
			num=num/10;
			
		}
		System.out.println("count of even number is:" +evennum);
		System.out.println("count of odd number is:" +oddnum);
		
			
	}

}
