package day8;

import java.util.Arrays;

public class stringmethods {

	public static void main(String[] args)
	{
		String S= "Gaurav Jagtap";
		
		//length of string
		int length=S.length();
		System.out.println(length);
		
		System.out.println();
		
		//concate string- join string
//		String s1="Gaurav";
//		String s2="Jagtap";
//		String s3="automation";
//		String s4="Java";
//		System.out.println(s1.concat(s2).concat(s3).concat(s4));

		//trim method- romeove space from right and left
		String s="   Welcome   ";
		System.out.println(s);
		System.out.println(s.trim());
		
		//CharAT method-returns character of string based on index
		
		String S1="Gaurav";
		System.out.println(S1.charAt(2));
		
		//contains method
		String S2="Gaurav";
		System.out.println(S2.contains("ra"));
		System.out.println(S2.contains("Ra"));
		
		//equals and equalsignorecase
		
		String S3="Gaurav";
		String S4="GAURAV";
		System.out.println(S3.equals(S4));
		
		
		//repalce
		String S5="Welcome to java welcome java python";
		System.out.println(S5.replace('e', 'X'));
		System.out.println(S5.replace("java", "and"));
		
		//substring- extract substring from main string
		String S6="Gaurav Jagtap";
		System.out.println(S6.substring(7, 10));
		
		//convert case- lower to upper case and vice versa
		
		String S7="Gaurav";
		System.out.println(S7.toUpperCase());
		System.out.println(S7.toLowerCase());
		
		//split
		String S8="gaurav@gmail.com";
		String n[]= S8.split("@");
		System.out.println(n[0]);
		System.out.println(n[1]);
		
		String S9="gaurav Jagtap";
		String st[]=S9.split(" ");
		System.out.println(st[0]);
		System.out.println(st[1]);
		
		String amount="$10,20,30";
		System.out.println(amount.replace("$","").replace(",", ""));
		
		String name="abc,zyz@gmail.com";
		String arr1[]= name.split(",");
		System.out.println(Arrays.toString(arr1));
		String arr2[]=arr1[1].split("@");
		System.out.println(Arrays.toString(arr2));
		System.out.println(arr1[0]);
		System.out.println(arr2[0]);
		System.out.println(arr2[1]);
		
		
		
		
		
		

		

	}

}
