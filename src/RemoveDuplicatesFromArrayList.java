

import java.util.ArrayList;
import java.util.HashSet;

public class RemoveDuplicatesFromArrayList {

	public static void main(String[] args) {
		
		
		ArrayList<Integer> list=new ArrayList<Integer>();
		list.add(10);
		list.add(12);
		list.add(10);
		list.add(40);
		list.add(12);
		list.add(50);
		
		System.out.println("Original arraylist:"+list);
		
		// Use HashSet to remove duplicates
		HashSet<Integer> set=new HashSet<Integer>(list);
		
		// Convert back to ArrayList if needed
		ArrayList<Integer> unique= new ArrayList<Integer>(set);
		
		System.out.println("Array list after removing duplicates:"+unique);
		
		
	}

}
