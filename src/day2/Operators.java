package day2;

public class Operators {

	public static void main(String[] args) 
	{
		//Arithmetic operators  + - * / %
		int a=20,b=10;
		int result=a+b;
		System.out.println("sum of a & b is:"+result);
		System.out.println("sum of a & b is:"+(a+b));
		System.out.println("addition of a & b is:"+(a-b));
		System.out.println("multipication of a & b is:"+(a*b));
		System.out.println("division of a & b is:"+(a/b));
		System.out.println("modulo division of a & b is:"+(a%b));
		
		
		//relational operators
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		System.out.println(a!=b);
		System.out.println(a==b);
		
		boolean res=a>b;
		System.out.println(res);
		
		
		//logical operators  && || !   returns boolean value
		
		boolean x=true,y=false;
		System.out.println(x&&y);
		System.out.println(x||y);
		System.out.println(!x);
		
		boolean b1=10>20;
		System.out.println(b1);
		
		boolean b2=20>10;
		System.out.println(b2);
		
		System.out.println(b1&&b2);
		System.out.println(b1||b2);
		
		//increment and decrement operator
//		int A=10;
//		System.out.println(A);
////		A=A+1;
//		A++;
//		System.out.println(A);
		
//		int A=10;           //post increment operator
//		int result1=A++;
//		System.out.println(result1);
		
		int A=10;           //pre incremented
		int result1=++A;
		System.out.println(result1);
		
		
		
		
		
		
		
		
		
		

	}

}
