 //ReverseWordsInAStringWithoutChangingTheirPositions
package com.version3;
public class RWIASWCTP {
	public static void reverse(String str) {
		String arr[] = str.split(" ");
		StringBuffer revString = new StringBuffer();
		
		for(int i = 0; i < arr.length; i++) {
			StringBuffer word = new StringBuffer(arr[i]);
			word.reverse();
			revString.append(word);
			if(i != arr.length - 1) {
				revString.append(" ");
			}
		}
		System.out.println(revString.toString());
	}

	public static void main(String[] args) {
		reverse("Veera Venkata Hari Hara Verra Mallu");
		reverse("Naga Venkata Sathya Mounika");
		reverse("Salaar Devara Danger David");

	}

}
