package list_set;

import java.util.LinkedHashSet;

//Check whether the element is the list exist or not

public class QQ_19 {
	
	public static void main(String[] args) {
		
		LinkedHashSet<Integer> num = new LinkedHashSet<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		
		System.out.println(num.contains(20));
	}

}
