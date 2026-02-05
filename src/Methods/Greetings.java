package Methods;

public class Greetings 
{
	//no param   no return value
	
	void m1()
	{
		System.out.println("Hello");
	}
	
	// no param   returns value
	
	String m2()
	{
		return("How are you");
	}
	
	//Takes param    no return value
	
	void m3(String name)
	{
		System.out.println("Hello"+ " "+name);
	}
	
	// Takes param   returns value
	
	String m4(String name)
	{
		return "Hello"+" " + name;
	}
}
