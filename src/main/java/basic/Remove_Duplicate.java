package basic;

import java.util.Scanner;

public class Remove_Duplicate {

	public static void main(String[] args) {

		//take string from user
		System.out.println("Enter a string: "); // programming
		Scanner sc = new Scanner(System.in);
		String str1 = sc.nextLine();
		
		//empty string
		String str2 = "";
		
		//traverse through string char 
		for(int i = 0 ; i < str1.length() ; i++) {
			char current = str1.charAt(i) ; 
			
			//indexOf(current) == -1 means current char in not present in string
			if (str2.indexOf(current) == -1)
					str2 = str2 + current;
		}
		
		System.out.println(str2);
		sc.close();
 	}
}
