import java.util.Scanner;
class Book{
	String title;
	String author;
	boolean issued;
	static int totalIssuedBooks;
	Book(String title,String author,boolean issued){
		this.title=title;
		this.author=author;
	    this.issued=issued;
		if(issued){
			totalIssuedBooks++;
		}
	}
	public void setTitle(String title){
		this.title=title;
	}
	
	public String getTitle(){
		return title;
	}
	public void setAuthor(String author){
		this.author=author;
	}
	public String getAuthor(){
		return author;
	}
	public void setIssued(boolean issued){
		this.issued=issued;
	}
	public boolean getIssued(){
		return issued;
	}
	public static void showTotalIssued(){
		System.out.println("Total issued books: "+ totalIssuedBooks);
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the name of  the book");
		String title1=sc.nextLine();
		String author1=sc.nextLine();
		boolean issued1=sc.nextBoolean();
		sc.nextLine();
		Book b1= new Book(title1,author1,issued1);
		System.out.println("Enter the name of  the book");
		String title2=sc.nextLine();
		String author2=sc.nextLine();
	    boolean issued2=sc.nextBoolean();
		sc.nextLine();
		Book b2= new Book(title2,author2,issued2);
		System.out.println("Enter the name of  the book");
		String title3=sc.nextLine();
		String author3=sc.nextLine();
		boolean issued3=sc.nextBoolean();
		Book b3=new Book(title3,author3,issued3);
		System.out.println("Book1 issued? "+b1.getIssued());
		System.out.println("Book2 issued? "+b2.getIssued());
		System.out.println("Book3 issued? "+b3.getIssued());
		
		Book.showTotalIssued();
	}
}