class Customer{
	String name;
	String ticketType="Normal";
	static int ticketSold=0;
	Customer(String name){
		this.name=name;
		ticketSold++;
	}
	Customer(String name,String ticketType){
		this.name=name;
		this.ticketType=ticketType;
		ticketSold++;
	}
	//getter
	public String getName(){
		return name;
	}
	public String getTicket(){
		return ticketType;
	}
	
	public static void totalTicketsSold(){
		System.out.println("Total Tickets Sold: "+ticketSold);
	}		
}

class Ques7{
	public static void main(String[] args){
		Customer c1=new Customer("Rahul");
		Customer c2=new Customer("Pooja","Premium");
		Customer c3=new Customer("Amit");
		
		System.out.println("Customer1: Name: "+c1.getName()+", Ticket: "+c1.getTicket());
		System.out.println("Customer2: Name: "+c2.getName()+", Ticket: "+c2.getTicket());
		System.out.println("Customer3: Name: "+c3.getName()+", Ticket: "+c3.getTicket());
		Customer.totalTicketsSold();
		
	}
}