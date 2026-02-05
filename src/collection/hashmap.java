package collection;

import java.util.HashMap;

public class hashmap {

	public static void main(String[] args) {
		
		//decleration
		
		HashMap<Integer,String> hs=new HashMap<Integer,String>();
		
		//add pairs
		hs.put(001, "John");
		hs.put(002, "Mark");
		hs.put(002, "harry");
		hs.put(003, "Sophie");
		
		System.out.println(hs);
		
		//size of hashmap
		System.out.println(hs.size());
		
		//remove pair
		hs.remove(003);
		System.out.println(hs);
		
		//access value of key
		
		System.out.println(hs.get(001));
		
		//get all keys
		System.out.println(hs.keySet());
		
		//get all values
		System.out.println(hs.values());
		
		
		
		

	}

}
