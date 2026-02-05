package constructors;

public class constructorsdemo 
{
	int x;
	int y;
	//default constructor
	constructorsdemo()
	{
		x=10;
		y=20;
		
	}
	
	constructorsdemo(int a, int b)
	{
		x=a;
		y=b;
	}
	
	void sum()
	{
		System.out.println(x+y);
	}
}
