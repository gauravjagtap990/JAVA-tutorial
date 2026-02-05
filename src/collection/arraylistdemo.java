package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class arraylistdemo {

	public static void main(String[] args) {
		
		//declaration
		ArrayList mylist=new ArrayList();
		//List mylist=new ArrayList();
		
		//adding data into arraylist
		
		mylist.add(100);
		mylist.add(10.5);
		mylist.add("Gaurav");
		mylist.add('G');
		mylist.add(true);
		mylist.add(100);
		mylist.add(null);
		mylist.add(null);
		
		//size of array list
		
		System.out.println(mylist.size());      
		System.out.println("Data of arraylist is:"+mylist);
		
		//remove element from arraylist
		
		mylist.remove(5);
		System.out.println("After removing:"+mylist);
		
		//insert element to arraylist
		mylist.add(3,"G9");
		System.out.println("After insertion:"+mylist);
		
		//modify element in arraylist
		mylist.set(4, "GJ");
		System.out.println("After moifying:"+mylist);
		
		//extract specific element in arraylist
		System.out.println("Exact element:"+mylist.get(3));
		
		//read all element from arraylist
		//using for loop
		for(int i=0; i<=mylist.size()-1; i++)
		{
			System.out.println(mylist.get(i));
		}
		
		//using enhanced for loop
		for(Object x:mylist)
		{
			System.out.println(x);
		}
		
		//using iterator
		Iterator it=mylist.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		
		//remove all elements
		mylist.clear();
		System.out.println(mylist);
		
		
	}

}
