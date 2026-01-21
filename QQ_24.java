package list_set;

import java.util.ArrayList;
import java.util.LinkedHashSet;

//convert list into array and print 

public class QQ_24 {
	
	public static void main(String[] args) {
		
      ArrayList<Integer> num = new ArrayList<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		
		Integer[] arr = num.toArray(new Integer[0]);
		
		for (Integer i : arr) {
			System.out.println(i);
			
		}
		
		
	}

}
