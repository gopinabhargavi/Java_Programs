package com.version1;
public class SingleDimArray2 {
	public static void main(String[] args) {
		
		int arr[] = new int[5];
		
		//initializing values:
		arr[3] = 43;
		arr[4] = 90;
		arr[1] = 78;
		arr[2] = 93;
		arr[0] = 63;
		
		for(int i :arr) {
			System.out.println(i);
		}
		
//		for(int index = 0; index <= arr.length-1; index++) {
//			System.out.print(arr[index]+ " ");
//		}
		
		System.out.println();
		
		// reverse of array :
		for(int index = arr.length-1; index >= 0; index--) {
			System.out.print(arr[index]+ " ");
		}
	}

}
