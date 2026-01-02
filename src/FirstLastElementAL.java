

import java.util.ArrayList;
import java.util.List;

public class FirstLastElementAL {

	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		
		list.add("Apple");
		list.add("Banana");
		list.add("Carrot");
		list.add("Beans");
		list.add("strawberry");
		System.out.println(list);
		if(!(list.isEmpty()))
		{
			System.out.println("The first element in the array list is:"+list.get(0));
			System.out.println("The last element from the array list is:"+list.get(list.size()-1));
		}
		else
		{
			System.out.println("Array list is empty");
		}
	}

}
