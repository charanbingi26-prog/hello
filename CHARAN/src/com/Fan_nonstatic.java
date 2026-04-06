package com;

public class Fan_nonstatic {
	String shape;
	String color;
	int price;
	String company;
	public void rotate() {
		System.out.println("fan is rotating");
	}
	public static void main(String[] args) {
		Fan_nonstatic obj=new Fan_nonstatic();
		System.out.println(obj.shape="Circle");
		System.out.println(obj.color="White");
		System.out.println(obj.price=2000);
		System.out.println(obj.company="usha");
		obj.rotate();
	}

}



