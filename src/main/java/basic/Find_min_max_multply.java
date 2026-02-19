package basic;

import java.util.HashMap;

public class Find_min_max_multply {
	public static void main(String[] args) {
		int[] arr= {2,3,4,6,7,9};
		int max=arr[0];
		int min=arr[0];
		
		for(int num:arr) {
			if(num > max) {
				max = num;
			}
			if(num < min) {
				min = num;
			}
		}
		System.out.print("Multiplication of max and min : "+max*min);
	}
}
