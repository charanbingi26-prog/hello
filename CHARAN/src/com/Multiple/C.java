package com.Multiple;

public class C implements A,B{
	public void showA() {
		System.out.println("Interface A method");
	}
	public void showB() {
		System.out.println("Interface B method");
	}
	public static void main(String[] args) {
		C obj=new C();
		obj.showA();
		obj.showB();
		
	}

}
