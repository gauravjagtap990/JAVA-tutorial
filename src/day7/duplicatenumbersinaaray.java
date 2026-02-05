package day7;

public class duplicatenumbersinaaray {

	public static void main(String[] args) {
		int a[]= {10,20,10,10,10,20};
		int duplicate_number=10;
		int count=0;
		for(int i=0;i<=a.length-1;i++)
		{
			if(a[i]==duplicate_number)
			{
				count++;
			}
		}
		System.out.println("the number of duplicate are:"+count);

	}

}
