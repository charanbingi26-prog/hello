package com;

public class Book {
	private String title;
	private String author;
	private int Noofpages;
	private int cost;
	public Book(){
		
	}
	public Book(String title1,String author,int Noofpages,int cost) {
		title=title1;
		this.author=author;
		this.Noofpages=Noofpages;
		this.cost=cost;
				 
	}
	public void settitle(String title) {
		this.title=title;
	}
	public String gettitle() {
		return title;
	}
	public void setauthor(String author) {
		this.author=author;
		
	}
	public String getauthor() {
		return author;
	}
	public void setNoofpages(int Noofpages) {
		this.Noofpages=Noofpages;
	}
	public int getNoofpages() {
		return Noofpages;
	}
	public void setcost(int cost) {
		this.cost=cost;
	}
	public int getcost() {
		return cost;
	}
	public void display() {
		System.out.println("Name of the book: "+gettitle());
		System.out.println("Author of the book: "+getauthor());
		System.out.println("No.of pages of the book: "+getNoofpages());
		System.out.println("Cost of the book: "+getcost());
	}
	public static void main(String[] args) {
		System.out.println("Book details ");
		Book b=new Book();
		System.out.println(b.title="hyyy");
		b.settitle("Avengers");
		b.setauthor("Tony Stark");
		b.setNoofpages(12);
		b.setcost(120);
		b.display();
		System.out.println("--------------------------------------------");
		b.settitle("Avengers Infinity War");
		b.setauthor("Doctor strange");
		b.setNoofpages(12);
		b.setcost(230);
		b.display();
		System.out.println("---------------------------------------------");
		System.out.println("---------------------------------------------");
		System.out.println("Modify the no.of pages of book2");
		b.setNoofpages(123);
		b.display();
	
	}

}
