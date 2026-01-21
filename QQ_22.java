package list_set;

import java.util.ArrayList;

//to reverse element in a list using for each loop

public class QQ_22 {
	
	public static void main(String[] args) {
		
		ArrayList<Integer> num = new ArrayList<Integer>();
		
		num.add(10);
		num.add(20);
		num.add(30);
		num.add(40);
		num.add(50);
		num.add(60);
		
		for(int i = num.size() - 1; i >= 0; i--) {
			System.out.print(num.get(i) + " ");
		}
		
		
		
	}

}
