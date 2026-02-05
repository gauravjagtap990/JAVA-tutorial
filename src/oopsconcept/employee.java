package oopsconcept;

public class employee {
	
	//variables of class
	int eid;
	String ename;
	String job;
	int salary;
	
	
	//Methods
	void display()
	{
		System.out.println(eid);
		System.out.println(ename);
		System.out.println(job);
		System.out.println(salary);
	}

	/*public static void main(String[] args) 
	{
		employee emp1=new employee();     //object creation
		emp1.eid=101;
		emp1.ename="John";
		emp1.job="Testing";
		emp1.salary=200000;
		emp1.display();
		
		employee emp2=new employee(); 
		emp2.eid=102;
		emp2.ename="Mark";
		emp2.job="QA";
		emp2.salary=250000;
		emp2.display();
		

	}*/

}
