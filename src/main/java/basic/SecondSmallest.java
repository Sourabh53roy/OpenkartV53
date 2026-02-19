package basic;

public class SecondSmallest {
	public static void main(String[] args) {
		int[] arr = {1,1,1,1,1};
		int smallest = Integer.MAX_VALUE ;
		int secondSmallest = Integer.MAX_VALUE ;
		
		for(int num : arr) {
			if(num < smallest) {
				secondSmallest = smallest ;
				smallest = num;
			}
			else if(num < secondSmallest && num != smallest) {
				secondSmallest = num ;
			}
		}
		if (secondSmallest == Integer.MAX_VALUE) {
			System.out.println("No second number is found");
		}
		else {
			System.out.print(secondSmallest);
		}
	}
}
