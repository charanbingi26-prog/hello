package com;

public class Spy {
	public static void main(String[] args) {
		int sum=0;
		int pro=1;
		for  (int i=1;i<=10;i++) {
			sum+=i;
			pro*=i;
		}
		if (sum==pro) {
			System.out.println("SPY");
			
		}
		else {
			System.out.println("Not SPY");
		}
	}
}