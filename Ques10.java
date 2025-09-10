class Student{
	int rollno;
	String name;
	int marks;
	Student(int rollno,String name,int marks){
		this.rollno=rollno;
		this.name=name;
		this.marks=marks;
	}
	//setters
	public void setRollno(int rollno){
		this.rollno=rollno;
	}
	public void setName(String name){
		this.name=name;
	}
	public void setMarks(int marks){
		this.marks=marks;
	}
	//getter
	public int getRollno(){
		return rollno;
	}
	public String getName(){
		return name;
	}
	public int getMarks(){
		return marks;
	}
}

class Ques10{
	public static void main(String[] args){
		Student s1=new Student(28,"Niket",50);
		System.out.println("Roll no="+s1.getRollno()+", Name="+s1.getName()+", Marks="+s1.getMarks());
		s1.setName("Niku");
		System.out.println("Roll no="+s1.getRollno()+", Name="+s1.getName()+", Marks="+s1.getMarks());
	}
}