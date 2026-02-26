package com.Leetcode_Programs;
import java.util.HashMap;
public class Leetcode_Program_1 {
	public static int[] twoSum(int[] nums, int target) {
	HashMap<Integer, Integer> hm = new HashMap<Integer, Integer >();
	for(int i = 0; i < nums.length; i++) {
	    for(int j = i + 1; j < nums.length ; j++) {
	    	for(int k = j + 1; k < nums.length ; k++) {
	        if(nums[i] + nums[j] + nums[k]== target) {
	            return new int[]{i, j, k};
	        }
	    }
	}
	}
	 return new int[] {};
	}
	public static void main( String [] args) {
       
		int []nums = {2,7,11,15,22};
		int target = 37;
		int sum =0;
		for(int i=0;i<4;i++) {
			sum = nums[i]+nums[i+1];
			if(sum==target) {
				System.out.println(i+"-"+"-"+(i+1));
			}
		}
//		int [] result = twoSum(nums , target);
//		System.out.println("index is:" + result[0] + ":" + result[1]);
	}
}
