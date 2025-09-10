class Ticket{
	String passengerName;
	int ticketNo;
	static int counter =5000;
	Ticket(String passengerName){
		this.passengerName=passengerName;
		counter++;
		this.ticketNo=counter;
	}
	//getter
	public String getName(){
		return passengerName;
	}
	public void display(){
		System.out.println("Ticket No.: "+ticketNo+", Passenger: "+passengerName);
	}
}

class Ques20{
	public static void main(String[] args){
		Ticket t1=new Ticket("Rahul");
		Ticket t2=new Ticket("Priya");
		Ticket t3=new Ticket("Amit");
		t1.display();
		t2.display();
		t3.display();
	}
}