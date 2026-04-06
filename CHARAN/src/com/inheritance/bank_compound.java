package com.inheritance;

public class bank_compound extends Bankbalance{
	int PA;
	int time;
	int ROI;
	public void compound() {
		System.out.println("Compound interest "+(PA*time*ROI)/100);
		
	}
	public static void main(String[] args) {
		bank_compound b=new bank_compound();
		b.deposit(10000);
		b.withdraw(100);
		b.PA=10000000;
		b.time=2;
		b.ROI=5;
		b.compound();
	}

}
