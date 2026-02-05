package exceptionhandling;
import java.util.Scanner;
public class exceptions {

	public static void main(String[] args) {
		System.out.println("prog startred");
		
		//Example 1
		Scanner sc=new Scanner(System.in);
//		System.out.println("Enter a number");
//		int num=sc.nextInt();
//		System.out.println(100/num);
		
		//example 2
		int a[]=new int[5];
		System.out.println("enter position(0-4)");
		int pos=sc.nextInt();
		System.out.println("enter value");
		int val=sc.nextInt();
		a[pos]=val;
		System.out.println(a[pos]);
		
		System.out.println("prog completed");
		System.out.println("prog exited");

	}

}
