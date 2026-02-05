package inheritance;

class A               //parent
{
	int a=100;
	void display()
	{
		System.out.println(a);
	}
}

class B extends A
{
	int b=200;
	void show()
	{
		System.out.println(b);
	}
}

class C extends B
{
	int c=300;
	
	void print()
	{
		System.out.println(c);
	}
}


public class inhertiancetypes {

	public static void main(String[] args) {
		B bj=new B();
		C bj1=new C();
		System.out.println(bj.a);
		bj.display();
		System.out.println(bj.b);
		bj.show();
		System.out.println(bj1.a);
		bj1.display();
		System.out.println(bj1.b);
		System.out.println(bj1.c);
		bj1.print();

	}

}
