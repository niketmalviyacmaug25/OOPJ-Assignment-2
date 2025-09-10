import java.util.Scanner;
class Mobile{
	String model;
	static int totalMobiles=0;
	Mobile(String model){
		this.model=model;
		totalMobiles++;
	}
	public String getModel(){
		return model;
	}
	public static void showTotalMobiles(){
		System.out.println("Total mobiles :"+totalMobiles);
	}
	
	public static void main(String[] args){
		Scanner sc =new Scanner(System.in);
		System.out.println("enter the mobile name: ");
		String name=sc.nextLine();
		Mobile m1=new Mobile(name);
		System.out.println("enter the mobile name: ");
		String name1=sc.nextLine();
		Mobile m2=new Mobile(name1);
		
		System.out.println(m1.getModel());
		System.out.println(m2.getModel());
		
		Mobile.showTotalMobiles();
	}

}