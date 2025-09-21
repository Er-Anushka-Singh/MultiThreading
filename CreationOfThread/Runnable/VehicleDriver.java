package CreationOfThread.Runnable;



public class VehicleDriver {

	public static void main(String[] args) {
		Vehicle v1= new Vehicle("Car" ,7);
		Vehicle v2 =new Vehicle("Bike" ,4);
		
		Thread t1 = new Thread(v1);
		Thread t2 = new Thread(v2);
		
		t1.start();
		t2.start();
		
		

	}

}
