package basic;

public class SecondMax {
	public static void main(String[] args) {
		int[] arr = {1,9,11,12,8};
		int max = Integer.MIN_VALUE ;
		int secondmax = Integer.MIN_VALUE ;
		
		for(int num : arr) {
			if(num > max) {
				secondmax = max ;
				max = num;
			}
			else if(num > secondmax && num != max) {
				secondmax = num ;
			}
		}
		if (secondmax == Integer.MIN_VALUE) {
			System.out.println("No second highest number found");
		}
		else {
			System.out.print("second max number :"+secondmax);
		}
	}
}
