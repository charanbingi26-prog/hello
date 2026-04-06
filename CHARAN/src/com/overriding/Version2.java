package com.overriding;

public class Version2 extends WhatsappVersion{
	public void chat() {
		System.out.println("Shifted to double ticks");
	}
	public void call() {
		System.out.println("Shifted to Audio calls and as well as Video calls");
	}
	public void status() {
		System.out.println("Status upload only images");
	}

}
