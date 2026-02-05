package typecasting;

class parent
{
	String name="John";
	
	void m1() 
	{
		System.out.println("parent");
	}
}

class child extends parent{
	int id=1;
	
	void m2() 
	{
		System.out.println("child");
	}
}



public class typecastingforobject1 {

	public static void main(String[] args) {
		
//		child ch=new child();
//		System.out.println(ch.id);
//		System.out.println(ch.name);
//		ch.m1();
//		ch.m2();
		
	parent p=new child();
	System.out.println(p.name);
	p.m1();
	
	}

}
