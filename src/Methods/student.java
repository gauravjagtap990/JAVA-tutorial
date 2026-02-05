package Methods;

public class student {
	int sid;
	String sname;
	char sgrade;
	
	void studinfo(){
		System.out.println(sid+ " "+ sname+ " "+ sgrade);
	}
	
	void setstudentdata(int id,String name,char grade)
	{
		sid=id;
		sname=name;
		sgrade=grade;
	}
	
	//using constructors
	student(int id,String name,char grade)
	{
		sid=id;
		sname=name;
		sgrade=grade;
	}

}
