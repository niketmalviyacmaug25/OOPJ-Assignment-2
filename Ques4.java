//import java.util.Scanner;
class Employee{
	String name;
	double salary;
	int yearsOfService;
	static int totalEmployees =0;
	
	Employee(String name,double salary,int yearsOfService){
		this.name=name;
		this.salary=salary;
		this.yearsOfService=yearsOfService;
		totalEmployees++;
	}
	//getters
	public String getName(){
		return name;
	}
	public double getSalary(){
		return salary;
	}
	public int getYOS(){
		return yearsOfService;
	}
	//setters
	public void setName(String name){
		this.name=name;
	}
	public void setSalary(double salary){
		this.salary=salary;
	}
	public void setYOS(int yearsOfService){
		this.yearsOfService=yearsOfService;
	}
	public double calculateBonus(){
		if(yearsOfService>5){
			return(salary*5/100);
		}else{
			return 0;
			
	}
	}
	public static void showTotalEmployee(){
		System.out.println("Total Employee :"+totalEmployees);
	}

}

class Ques4{
	public static void main(String[] args){
		Employee e1=new Employee("Niket",150000,6);
		Employee e2=new Employee("Anita",120000,3);
		Employee e3=new Employee("Rahul",100000,5);
		
		System.out.println("Employee name :"+e1.getName());
		e1.setName("Ravi");
		System.out.println("Employee name :"+e1.getName());
		
		System.out.println("Employee "+e1.getName()+" Bonus: "+e1.calculateBonus()); 
		System.out.println("Employee "+e2.getName()+" Bonus: "+e2.calculateBonus()); 
		System.out.println("Employee "+e3.getName()+" Bonus: "+e3.calculateBonus()); 
		
		Employee.showTotalEmployee();
		
		
	}
}