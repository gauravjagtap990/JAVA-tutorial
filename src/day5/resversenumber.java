package day5;

public class resversenumber {

	public static void main(String[] args) 
	{
		
		int num=121;
		int rev=0;
		while(num!=0)
		{
			rev=rev*10+num%10;
			num=num/10;
		}
		System.out.println(rev);
		if(num==rev)
		{
			System.out.println("number is palandrome");
		}
		else
		{
			System.out.println("number is not palandrome");
		}
	}

}
