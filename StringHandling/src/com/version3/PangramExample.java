package com.version3;
public class PangramExample {
	public static void checkPangram(String str) {
		str = str.toLowerCase();
		boolean isPangram = true;
		String message = "abcdefghijklmnopqrstuvwxyz";
		
		String alphabets[] = message.split("");
		
		for(String alphabet : alphabets) {
			if(str.contains(alphabet)) {
				continue;
			}else {
				isPangram = false;
				break;
			}
		}
		if(isPangram) {
			System.out.println("Given String is a Pangram String");
		}else {
			System.out.println("Given String is a not Pangram String");
		}
	}
	
	
	public static void main(String[] args) {
		checkPangram("The quick brown fox jumps over the lazy dog");
		checkPangram("Veera Venkata Kanaka maha bhagyamma");
		checkPangram("pack my box with five dozen liquor jugs");
		checkPangram("Sphinx of black quartz, judge my vow");

	}

}
