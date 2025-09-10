class Book{
	int bookId;
	String title;
	String author;
	Book(int bookId, String title,String author){
		this.bookId=bookId;
		this.title=title;
		this.author=author;
	}
	//getter
	public int getId(){
		return bookId;
	}
	public String getTitle(){
		return title;
	}
	public String getAuthor(){
		return author;
	}
	//setter
	public void setId(int bookId){
		this.bookId=bookId;
	}
	public void setTitle(String title){
		this.title=title;
	}
	public void setAuthor(String author){
		this.author=author;
	}
	
}

class Library{
	String LibraryName;
	static int totalBooks=0;
	
	Library(String LibraryName){
		this.LibraryName=LibraryName;
	}
	public void addBook(Book b){
		totalBooks++;
		System.out.println("Book added: "+b.getId()+" title ="+b.getTitle()+" written by "+b.getAuthor());
	}
	
	public static void displayTotlaBooks(){
		System.out.println("Total Books in all librariew are "+totalBooks);
	}
}




class Ques17{
	public static void main(String[] args){
		Library lib=new Library("ZS Library");
		
		Book b1=new Book(101,"Harry Potter","JK Rowling");
		Book b2=new Book(102,"Ricjh Dad Poor Dad","Robert Kiossek");
		
		lib.addBook(b1);
		lib.addBook(b2);
		Library.displayTotlaBooks();
	}
}