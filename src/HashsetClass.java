

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashsetClass {

	public static void main(String[] args) {
		//Non generic
		Set s=new HashSet();
		s.add("harshitha");
		s.add(10);
		s.add(15);
		s.add('a');
		s.add(true);
		s.add(null);
		
		System.out.println(s);

	}

}
