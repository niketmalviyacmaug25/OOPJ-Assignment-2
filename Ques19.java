class Vehicle{
	String regNo;
	String ownerName;
	String vehicleType;
	static int VechileCount=1;
	Vehicle(String ownerName,String vehicleType){
		this.regNo="MH-2025-"+VechileCount;
		this.ownerName=ownerName;
		this.vehicleType=vehicleType;
		VechileCount++;
        }
	//getter
	public String getRegNo(){
		return regNo;
	}
	public String getname(){
		return ownerName;
	}
	public String getvehicleType(){
		return vehicleType;
	}
	public static void VehicleReg(){
		System.out.println("Welcome to CDAC Vehicle Registration Portal");
	}	
}


class Ques19{
	public static void main(String[] args){
		Vehicle v1=new Vehicle("Niket","two-wheeler");
		Vehicle v2=new Vehicle("Niket","four-wheeler");
		Vehicle.VehicleReg();
		System.out.println("Reg no:"+v1.getRegNo()+", Name"+v1.getname()+", vehicle Type"+v1.getvehicleType());
		System.out.println("Reg no:"+v2.getRegNo()+", Name"+v2.getname()+", vehicle Type"+v2.getvehicleType());
	}
}