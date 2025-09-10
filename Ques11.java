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
	
	public String calculateGrade(){
		if(marks>=80){
			return "A";
		}
		else if(marks>=60){
			return "B";
		}else if (marks>=40){
            return "C";
		}else {
            return "Fail";
		}			
	}
	
}

class Ques11{
	public static void main(String[] args){
		Student s1=new Student(28,"Niket",50);
		Student s2=new Student(01,"Surya",90);
		
		System.out.println("Roll no="+s1.getRollno()+", Name="+s1.getName()+", Marks="+s1.getMarks()+", Grade="+s1.calculateGrade());
		System.out.println("Roll no="+s2.getRollno()+", Name="+s2.getName()+", Marks="+s2.getMarks()+", Grade="+s2.calculateGrade());
	}
}