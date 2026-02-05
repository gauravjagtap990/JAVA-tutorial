package day7;

import java.util.Scanner;

public abstract class takinginputfromkeyboard {

	public static void main(String[] args) 
	{
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter a number:");
		//int num=s.nextInt();
		//double num=s.nextDouble();
		String num=s.next();
		
		System.out.println("Entered number by user is:"+num);
	}

}
