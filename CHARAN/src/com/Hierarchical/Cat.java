package com.Hierarchical;

public class Cat extends Animal{
	void meow() {
		System.out.println("Cat is Meowing");
	}
	public static void main(String[] args) {
		Cat C=new Cat();
		C.meow();
		C.eat();
		Dog D= new Dog();
		D.Bark();
		D.eat();
	}

}
