package day2;

public class Swappingtwonumbers {

	public static void main(String[] args) 
	{
		
		//Method 1
//		int a=1,b=2;
//		System.out.println("before swapping values are:a="+a+ "and b="+b);
//		a=a+b;  //3
//		b=a-b;  //3-2=1
//		a=a-b;
		
		//System.out.println("before swapping values are:a="+a+ "and b="+b);
		
		//Method 2
		int A=1,B=2;
		int temp=A;   
		A=B;
		B=temp;
		System.out.println("After swapping:A="+A+ "and B="+B);
		  

	}

}
