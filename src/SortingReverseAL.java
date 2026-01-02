

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortingReverseAL {

	public static void main(String[] args) {


		List<Integer> l=new ArrayList<Integer>();

		l.add(10);
		l.add(5);
		l.add(9);
		l.add(15);
		l.add(12);
		Collections.sort(l);
		System.out.println(l);
		Collections.reverse(l);
		System.out.println(l);
		
		List<String> l1=new ArrayList<String>();

		l1.add("Harshitha");
		l1.add("Sindhu");
		l1.add("Manas");
		l1.add("Akash");
		l1.add("Pavan");
		Collections.sort(l1);
		System.out.println(l1);
		Collections.reverse(l1);
		System.out.println(l1);
		
		
		
		
	}

}
