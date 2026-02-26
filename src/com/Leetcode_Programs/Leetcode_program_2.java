package com.Leetcode_Programs;

public class Leetcode_program_2 {
	public static int max_profit(int [] prices) {
		int min_prices = Integer.MAX_VALUE;
		int max_profit = 0 ;
		
		for( int price : prices ) {
			if(price < min_prices) {
			min_prices = price ;
			}
			else {
				int profit = price - min_prices ;
				max_profit = Math.max(max_profit, profit);
			}
		}
		return max_profit;
		
	}
	public static void main (String [] args) {
		int [] prices = {1, 7, 5, 3, 6, 4};

		System.out.println(max_profit(prices));
	}
}
