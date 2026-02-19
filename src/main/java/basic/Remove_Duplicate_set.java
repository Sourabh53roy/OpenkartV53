package basic;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class Remove_Duplicate_set {
	
	public static void main(String[] args) {
		
		//take string from user
		System.out.println("Enter a string: "); // programming
		Scanner sc = new Scanner(System.in);
		String str1 = sc.nextLine();
		
		//declare a linked hash set for maintain order
		LinkedHashSet<Character> set = new LinkedHashSet<>();
		
		for (char c : str1.toCharArray()) {
			set.add(c);
		}
		
		//created a stringBuilder string and insert all element in set
		StringBuilder sb = new StringBuilder();
		for(char ch : set)
			sb.append(ch);
		
		
		//convert stringBuilder o string
		String str2 = sb.toString();
		System.out.println(str2);
		
		//close stringBuilder
		sc.close();
	}
}
