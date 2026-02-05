package typecasting;



public class typecasting {

	public static void main(String[] args) 
	{
		//upcasting   converting value from smaller to higher
		
		int a=100;
		long b=a;
		System.out.println(b);
		
		float f=10.9f;
		double d=f;
		System.out.println(d);
		
		//downcasting converting value from larger to smaller
		
		long l=1988766;
		int i=(int)l;
		System.out.println(i);
		
		double dd=928.876;
		float ff= (float)dd;
		System.out.println(ff);
		
		

	}

}
