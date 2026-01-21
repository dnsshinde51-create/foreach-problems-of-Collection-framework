package list_set;

import java.util.TreeSet;

//remove duplicates

public class QQ_21 {
	
	public static void main(String[] args) {
		
      TreeSet<Integer> num = new TreeSet<Integer>();
      
      num.add(10);
      num.add(20);
      num.add(30);
      num.add(40);
      num.add(10);
      num.add(60);
      
      System.out.println(num);
	}

}
