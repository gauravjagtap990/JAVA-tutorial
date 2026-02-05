package day11;


interface shape
{
	int length=10;
	int width=20;
	
	void circle();    //abstract method
	
	default void square()
	{
		System.out.println("Square");
	}
	
	static void rectangle()
	{
		System.out.println("rectangle");
	}
	
}


public class Interface implements shape 

{
	public void circle()
	{
		System.out.println("circle");
	}

	public static void main(String[] args) 
	{
		Interface e=new Interface();
		e.square();
		e.circle();
		shape.rectangle();
		

	}

}
