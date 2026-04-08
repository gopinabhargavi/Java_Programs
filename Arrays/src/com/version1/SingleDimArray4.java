package com.version1;
public class SingleDimArray4 {
	public static void main(String[] args) {
		
		int arr[] = new int[]{63, 78, 93, 43, 90};
		
//		int arr[] = new int[5];
//		
//		//initializing values:
//		arr[3] = 43;
//		arr[4] = 90;
//		arr[1] = 78;
//		arr[2] = 93;
//		arr[0] = 63;
		
		for(int index = 0; index <= arr.length-1; index++) {
			System.out.print(arr[index]+ " ");
		}
		
		System.out.println();
		
		// reverse of array :
		for(int index = arr.length-1; index >= 0; index--) {
			System.out.print(arr[index]+ " ");
		}
	}

}
