package basic;

import java.util.Scanner;

public class ReverseStr {

	public static void main(String[] args) {
		System.out.print("Enter a string : ");
		Scanner sc = new Scanner(System.in);
		String str1 = sc.nextLine();
		
		char[] arr = str1.toCharArray();
		
		int left = 0;
		int right = arr.length - 1 ;
		
		while(left < right) {
			char temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			
			left++ ;
			right-- ;
		}
		String res = new String(arr);
		System.out.println(res);
		sc.close();
	}

}
