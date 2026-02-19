package basic;

public class Large_small_word {
	public static void main(String[] args) {
		String str1= "well done is better than well said";
		String[] words = str1.split("\\s+");
		String smallest = words[0];
		String largest = words[0];
		for(String word : words) {
			if(word.length() > largest.length()) {
				largest = word;
			}
			if(word.length() < smallest.length()) {
				smallest = word;
			}
		}
		System.out.println("largest : "+ largest + ", smallest : "+ smallest);
		
	}
}
