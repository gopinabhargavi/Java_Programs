package com.own1;

public class MoveZeroes {
	 public void Move(int[] nums) {

	        int t = 0;

	        
	        for(int i = 0; i < nums.length; i++) {
	            if(nums[i] != 0) {
	                nums[t] = nums[i];
	                t++;
	            }
	        }
	        while(t < nums.length) {
	            nums[t] = 0;
	            t++;
	        }

	        System.out.println("Array after moving zeroes to end:");
	        for(int x : nums) {
	            System.out.print(x + " ");
	        }
	    }
}
