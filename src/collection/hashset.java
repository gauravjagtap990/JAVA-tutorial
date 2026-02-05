package collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class hashset {

	public static void main(String[] args) {
		
		//declaration
		
		HashSet myset= new HashSet();
		//Set myset= new HashSet();
		
		//add data in hashset
		
		myset.add("Gaurav");
		myset.add(99);
		myset.add('G');
		myset.add(99);
		myset.add(10.9);
		myset.add(null);
		
		System.out.println(myset);
		
		//remove specific element
		myset.remove(null);
		System.out.println("After removing:"+myset);
		
		//insert element is not possible
		//access specific element not possible
		
		//convert hashset to arraylist
		
		ArrayList al= new ArrayList(myset);
		System.out.println(al);
		System.out.println(al.get(1));
		
		
		// read all elements using enhanced loop
		for(Object x:myset)
		{
			System.out.println(x);
		}
		
		//clear all elements
		myset.clear();
		System.out.println(myset);
		
		System.out.println(myset.isEmpty());
		
		
		
		
		
			
		
	}

}
