package basic;

import java.util.HashMap;

public class FindDuplicateChareter {

	public static void main(String[] args) {
		String str1= "capgeminim";
		char[] arr1 = str1.toCharArray();
		HashMap<Character,Integer> hp = new HashMap<>();
		for(char ch: arr1) {
			hp.put(ch, hp.getOrDefault(ch, 0)+1);
		}
		for(char key:hp.keySet()) {
			if(hp.get(key) == 2) {
				System.out.println(key);
			}
		}

	}

}
