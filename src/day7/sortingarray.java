package day7;

import java.util.Arrays;

public class sortingarray {

	public static void main(String[] args) 
	{
		int a[]= {100,300,900,650,400};
		//for(int i=0;i<=a.length-1;i++)
		System.out.println("before sorting...");
		System.out.println(Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("after sorting...");
		System.out.println(Arrays.toString(a));

	}

}
