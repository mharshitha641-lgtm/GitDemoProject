

import java.util.HashSet;

public class RemoveDuplicatesFromArray {

	public static void main(String[] args) {
		int[] array = {5, 2, 9, 1, 6, 2, 5}; 
		
		HashSet<Integer> obj1=new HashSet<Integer>();
		
		// Add elements of array into HashSet (duplicates are ignored)
		for(int ref: array)
		{
			obj1.add(ref);
		}
		
		// Print unique elements
		for(int ref2: obj1)
		{
			System.out.print(ref2+" ");
		}
		
	}

}
