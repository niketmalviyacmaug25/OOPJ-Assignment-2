class TeaCup{
	String teaType;
	static int totalCups=0;
	TeaCup(String teaType){
		this.teaType=teaType;
		totalCups++;
	}
	
	public String getteaType(){
		return teaType;
	}
	public static void showTotalCups(){
		System.out.println("Total cups made: "+totalCups);
	}
	
	public static void main(String[] args){
		TeaCup cup1=new TeaCup("Masala Cup");
		TeaCup cup2=new TeaCup("Green Cup");
		TeaCup cup3=new TeaCup("Red Cup");
		
		System.out.println(cup1.getteaType());
		System.out.println(cup2.getteaType());
		System.out.println(cup3.getteaType());
		
		TeaCup.showTotalCups();
		
	}

}