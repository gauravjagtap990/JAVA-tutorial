package day8;

public class palindromestring {

	public static void main(String[] args) 
	{
		
		String S="madam";
		String rev="";
		for(int i=S.length()-1; i>=0; i--)
		{
			rev=rev+S.charAt(i);
		}
		System.out.println(rev);
			
			if(rev.equalsIgnoreCase(S))
			{
				System.out.println("The string is palindrome");
			}
			else
			{
				System.out.println("string is not palindorme");
			}
				
	}

}
