class BankAccount{
	String name;
	double balance;
	private static double intrestRate;
	static {
		intrestRate=4.0;
		System.out.println("Intrest Rate initialized to "+intrestRate+"%");
	}
	BankAccount(String name, double balance){
		this.name=name;
		this.balance=balance;
	}
	//getters
	public String getName(){
		return name;
	}
    public double getBalance(){
	    return balance;
	}	
    public static double getintrest(){
		return intrestRate;
	}
	
	public void printDetails(){
		System.out.println("Name="+name+",Balance="+balance+",Intrest Rate="+intrestRate+"%");	
    }
	
}

class Ques8{
	public static void main(String[] args){
		BankAccount ba1 =new BankAccount("Rohit",5000.0);
		BankAccount ba2 =new BankAccount("Priya",15000.0);
		ba1.printDetails();
		ba2.printDetails();
	}
}

