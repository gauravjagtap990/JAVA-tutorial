package day8;

public class reversestring {

	public static void main(String[] args) 
	{
		
		String name="Gaurav";
		String rev="";
		for(int i=name.length()-1; i>=0; i--)
		{
			rev=rev+name.charAt(i);
		}
		System.out.println(rev);
		
		
		//Method 2
		StringBuffer s=new StringBuffer("Welcome");
		System.out.println(s.reverse());
		
		StringBuilder b=new StringBuilder("Porsche911");
		System.out.println(b.reverse());
		
	}
	
}
