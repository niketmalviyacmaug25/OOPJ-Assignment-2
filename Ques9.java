class Student{
	String name;
	String Class;
	static long TuitionFess;
	static{
		TuitionFess=30000;
		System.out.println("School tuition Fees Initialized: "+TuitionFess);
	}
	
	Student(String name,String Class){
		this.name=name;
		this.Class=Class;
	}
	//getter
	public String getName(){
		return name;
	}
	public String getClassData(){
		return Class;
	}
	public long getTuition(){
		return TuitionFess;
	}
	public void StudenDetails(){
		System.out.println("Name="+name+", Class="+Class+", Tuition Fees="+TuitionFess);
	}
	
}
class Ques9{
	public static void main(String[] args){
		
		Student s1=new Student("Anjali","10th");
		Student s2=new Student("Vikram","12th");
		s1.StudenDetails();
		s2.StudenDetails();
	
    }
	

}