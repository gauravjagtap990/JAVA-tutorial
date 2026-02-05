package day9;

public class statickeyword {
	
	static int a=10;
	int b=20;

	static void m1()
	{
		System.out.println("Message 1");
	}

	void m2()
	{
		System.out.println("Message 2");
	}
	
	void m()
	{
		System.out.println("Message 3");
	}
	public static void main(String[] args) {
		
		
		statickeyword sk=new statickeyword();
		//static methods can directly access static stuff (static variable and static method)
		m1();
		System.out.println(a);
		
		sk.m2();
		System.out.println(sk.b);
		
		
	}

}
