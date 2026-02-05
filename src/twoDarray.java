
public class twoDarray {

	public static void main(String[] args) 
	{
		//declare array approach 1
		//int a[][]= new int[3][2];
		
//		a[0][1]=100;
//		a[0][2]=300;
		
		//approach 2
		int a[][]= {	{100,200,700},
				{300,400,800},
				{500,600,900}
		};
					
			//size of an array
//		System.out.println("no. of rows:"+a.length);
//		System.out.println("no of columns:"+a[0].length);
		
		//print multiple values
		for(int r=0; r<a.length; r++)
		{
			for(int c=0; c<3; c++)
			{
				System.out.println(a[r][c]);
			}
				
		}
		
				
	}

}
