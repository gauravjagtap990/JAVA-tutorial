package day10;

class ABC
{
	void m1(int a)
	{
		System.out.println(a);
	}
	

	void m2(int b)
	{
		System.out.println(b);
	}
}

class xyz extends ABC
{
	void m2(int a)
	{
		System.out.println(a*a);
	}


	void m2(int a, int b)
	{
		System.out.println(a+b);
	}
}

public class overloadingVSoverriding {

	public static void main(String[] args) 
	{
		
		xyz obj=new xyz();
		obj.m1(20);
		obj.m2(10);
		obj.m2(50, 60);
		
	}


}

