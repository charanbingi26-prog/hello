package com;

public class Demo_Encap {
	private String name;
	public Demo_Encap() {
		
	}
	public Demo_Encap(int age,String name) {
		this.name=name;
	}
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public static void main(String[] args) {
		Demo_Encap D=new Demo_Encap();
		D.setName("Charan");
		String result=D.getName();
		System.out.println(result);
		
	}
}
	
