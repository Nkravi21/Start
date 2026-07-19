package Shambhusir;

import java.util.HashMap;

public class FrquencyByshambhusir {

	public static void main(String[] args) {
		int[]a= {12,18,12,20,18,12};
		HashMap<Integer, Integer>m=new HashMap<>();
		for(int x:a) {
			int val=m.getOrDefault(x, 0);
			m.put(x, val+1);
		}
		System.out.println(m);

	}

}
