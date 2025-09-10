class Passanger{
	String name;
	int age;
	String seatType="General";
	static int totalTicketBooked=0;
	Passanger(String name,int age){
		this.name=name;
		this.age=age;
		this.seatType=seatType;
		totalTicketBooked++;
	}
	//getter
	public String getName(){
		return name;
	}
	public int getAge(){
		return age;
	}
	public String getSeat(){
		return seatType;
	}
	
	Passanger(String name,int age, String seatType){
		this.name=name;
		this.age=age;
		this.seatType=seatType;
		totalTicketBooked++;
	}
	public static void totalPassangerBooked(){
	System.out.println("Total Passanger Booked: "+totalTicketBooked);
    }
	
}

class Ques6{
	public static void main(String[] args){
		Passanger p1=new Passanger("Ravi",25);
		Passanger p2=new Passanger("Anita",30,"AC Sleeper");
		Passanger p3=new Passanger("Suresh",40);
		
		System.out.println("Passanger1: Name: "+p1.getName()+", Age :"+p1.getAge()+", Seat : "+p1.getSeat());
		System.out.println("Passanger2: Name: "+p2.getName()+", Age :"+p2.getAge()+", Seat : "+p2.getSeat());
		System.out.println("Passanger3: Name: "+p3.getName()+", Age :"+p3.getAge()+", Seat : "+p3.getSeat());
		Passanger.totalPassangerBooked();
	}
}