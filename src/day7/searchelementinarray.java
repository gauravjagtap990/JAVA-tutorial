package day7;

public class searchelementinarray {

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		boolean status=false;
		for(int i=0;i<=+a.length-1;i++)
		{
			if(a[i]==5)
			{
				System.out.println("number found");
				status=true;
				break;
			}
		
		}
		if(status==false)
		
			System.out.println("number not found");
		
	}

}

