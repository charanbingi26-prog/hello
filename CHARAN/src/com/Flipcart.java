package com;

public class Flipcart {
	public void order(int num,int cvv,int balance) {
		System.out.println("Amount pay by debit card");
		
	}
	public void order(int num,int expdate) {
		System.out.println("Amount paid by credit card");
		
	}
	public void order(long mobileno,int upinumber,int amount) {
		System.out.println("amount paid by upi");
	}
	public void order(int amount) {
		System.out.println("Amount paid by cash on delivery");
	}
	public static void main(String[] args) {
		Flipcart f=new Flipcart();
		f.order(13000,234,2003);
		f.order(12324,231);
		f.order(9239494494l,1234,920);
		f.order(1213);
		
	}

}
