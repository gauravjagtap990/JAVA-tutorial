package day7;

import java.util.Arrays;

public class sortingstrings {

	public static void main(String[] args) 
	{
		
		String a[]= {"zander","Ajay","yondu","bob"};
		System.out.println("before sorting...");
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("after sorting...");
		System.out.println(Arrays.toString(a));
		
	}

}
