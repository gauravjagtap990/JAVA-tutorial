package day6;

public class singleadimensionarray {

	public static void main(String[] args) 
	{
		//declare array
		//approach 1
//		int a[]= new int[5];
//		a[0]=100;
//		a[1]=200;
//		a[2]=300;
//		a[3]=400;
//		a[4]=500;
		
		//apporch 2
		int a[]= {100,200,300,400,500};
		
		//length of array
		//System.out.println(a.length);;
		
		//print single value of array
		//System.out.println(a[4]);
		
		//print multiple value of array
//		for(int i=0; i<a.length; i++)
//		{
//			System.out.println(a[i]);
//		}
		
		//enhanced for loop
		for(int x:a)
		{
			System.out.println(x);
		}

	}

}
