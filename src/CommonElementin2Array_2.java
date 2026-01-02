

import java.util.HashSet;
import java.util.Set;

public class CommonElementin2Array_2 {

	public static void main(String[] args) {
		int[] array1 = {1, 2, 3, 4, 5};
	    int[] array2 = {4, 5, 6, 7, 8};
	    
	    // Use a set to store common elements
	    Set<Integer> common = new HashSet<>();
	    
	 // Convert second array to a set for quick lookup
	    Set<Integer> obj=new HashSet<>();
	    for(int ref:array2)
	    {
	    	obj.add(ref);
	    }
	    
	    // Check which elements in array1 are present in array2
        for (int obj2 : array1) {
            if (obj.contains(obj2)) {
                common.add(obj2);
            }
        }

        System.out.println("Common elements: " + common);
    }
}
