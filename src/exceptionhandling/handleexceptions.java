package exceptionhandling;

import java.util.Scanner;

public class handleexceptions {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		
		try {
			int num=sc.nextInt();
		System.out.println(100/num);
		}
		catch(Exception e)
		{
			System.out.println("enter valid number");
		}
		
		System.out.println("prog completed");
		System.out.println("prog exited");
	}

}
