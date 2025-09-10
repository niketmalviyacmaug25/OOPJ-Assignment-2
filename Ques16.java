class Employee{
	int id;
	String name;
	double basicSalary;
	static int counter=1001;
	
	Employee(){
		this.id=counter++;
		this.name="Unknown";
		this.basicSalary=20000;
	}
	Employee(String name,double basicSalary){
		this.id=counter++;
		this.name=name;
		this.basicSalary=basicSalary;
	}
	//getters
    public int getId(){
	    return id;
    }
    public String getname(){
		return name;
	}
    public double getSalary(){
	    return basicSalary;
    }
	
	public double calculateNetSalary(){
		double HRA=0.10*basicSalary;
		double DA=0.05*basicSalary;
		double PF=0.02*basicSalary;
		return HRA+DA-PF+basicSalary;
	}
}
class Ques16{
	public static void main(String[] args){
		Employee e1=new Employee("Niket",45000);
		Employee e2= new Employee();
		
		System.out.println("ID :"+e1.getId()+" ,Name:"+e1.getname()+" ,Salary"+e1.getSalary());
		System.out.println("Net Salary of "+e1.getname()+" is "+ e1.calculateNetSalary());
		System.out.println("ID :"+e2.getId()+" ,Name:"+e2.getname()+" ,Salary"+e2.getSalary());
		System.out.println("Net Salary of "+e2.getname()+" is "+ e2.calculateNetSalary());
	}
}