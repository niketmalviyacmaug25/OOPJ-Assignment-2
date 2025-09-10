class BankAccount{
	String accountHolder;
	long balance;
	BankAccount(String accountHolder, long balance){
		this.accountHolder=accountHolder;
		this.balance=balance;
	}
	//getter
	public String getAccount(){
		return accountHolder;
	}
	public long getBalance(){
	    return balance;
	}
	//setter
	public void setAccount(String accountHolder){
		this.accountHolder=accountHolder;
	}
	public void SetBalance(long balance){
		this.balance=balance;
	}
	
	
}

class Ques12{
	public static void main(String[] args){
		BankAccount ba1=new BankAccount("Suraya S. Murty",23000000L);
		
		System.out.println("Account Name="+ba1.getAccount()+", Balance="+ba1.getBalance());
	}
}