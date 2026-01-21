package list_set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;

//In Ascending order

public class QQ_20 {
	
	public static void main(String[] args) {
		
		LinkedHashSet<Integer> num = new LinkedHashSet<Integer>();
		
		num.add(10);
		num.add(70);
		num.add(50);
		num.add(60);
		num.add(20);
		num.add(40);
		num.add(30);
		
		ArrayList<Integer> list = new ArrayList<Integer>(num);
		Collections.sort(list);
		
		for (Integer i : list) {
			System.out.println(i);
			
		}
		
	}

}
