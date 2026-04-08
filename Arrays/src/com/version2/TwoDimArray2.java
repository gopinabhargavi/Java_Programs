package com.version2;
public class TwoDimArray2 {
	public static void main(String[] args) {
		
		String[][] arr = new String[2][3];
		
		arr[0][0] = "Bhargavi";
		arr[0][1] = "Saradha";
		arr[0][2] = "Bhaskar";
		
		arr[1][0] = "Mahesh";
		arr[1][1] = "Nikitha";
		arr[1][2] = "Jimin";
		
		for(int i = 0; i < arr.length; i++) {
			for(int j = 0; j < arr[i].length; j++) {
				System.out.print(arr[i][j]+ " ");
			}
		}

	}

}
