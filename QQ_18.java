package list_set;

import java.util.ArrayList;

//Finde the size of the list and print 1 and last element

public class QQ_18 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> num = new ArrayList<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		
		System.out.println(num.size());
		System.out.println(num.getFirst());
		System.out.println(num.getLast());
	
	}

}
