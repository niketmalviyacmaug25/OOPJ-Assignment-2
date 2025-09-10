class BankAccount{
	String accountHolder;
	double balance;
	BankAccount(String accountHolder, double balance){
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	//getter
	public String getAccount(){
		return accountHolder;
	}
	public double getBalance(){
	    return balance;
	}
	//setter
	public void setAccount(String accountHolder){
		this.accountHolder=accountHolder;
	}
	public void SetBalance(double balance){
		this.balance=balance;
	}
	public void deposit(double amount){
		if(amount>0){
			balance+=amount;
			System.out.println("Balance="+balance);
		}
		else{
			System.out.println("Desposity amount greater than 0");
	    }
	}
	
	
	public  void withdrawal(double amount){
		if(amount<balance){
			balance -= amount;
			System.out.println("Balance="+balance);
		}
		else{
			System.out.println("Insufficient amount for withdrawl");
		}
			
	}
	
		
	
}

class Ques13{
	public static void main(String[] args){
		BankAccount ba1=new BankAccount("Suraya S. Murty",2300000);
		BankAccount ba2=new BankAccount("Ram Pushmapa",4500000);
		
		System.out.println("Account Name="+ba1.getAccount()+", Balance="+ba1.getBalance());
		ba1.deposit(50000);
		System.out.println("Account Name="+ba1.getAccount()+", Balance="+ba1.getBalance());
		ba1.withdrawal(10000);
	}
}