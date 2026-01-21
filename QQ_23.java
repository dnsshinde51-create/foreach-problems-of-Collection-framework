package list_set;

import java.util.ArrayList;
import java.util.LinkedHashSet;

//cpy elemths from one list to another list

public class QQ_23 {
	
	public static void main(String[] args) {
		
   ArrayList<Integer> num = new ArrayList<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		
		LinkedHashSet<Integer> list = new LinkedHashSet<Integer>(num);
		
		for (Integer i : list) {
			System.out.println(i);
			
		}
		
		
	}

}
