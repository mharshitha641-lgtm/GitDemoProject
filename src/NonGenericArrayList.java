

import java.util.ArrayList;
import java.util.List;

public class NonGenericArrayList {

	public static void main(String[] args) {


		List l=new ArrayList();
		l.add("harshitha");
		l.add(10);
		l.add(15);
		l.add('a');
		l.add(true);
		
		System.out.println(l);
		
		l.add(69);
		l.add(false);
		System.out.println(l);
		
		l.remove(1);
		System.out.println(l);
		

	}

}
