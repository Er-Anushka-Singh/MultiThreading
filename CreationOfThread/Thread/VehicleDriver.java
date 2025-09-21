package CreationOfThread.Thread;

public class VehicleDriver {

	public static void main(String[] args) {
		 Vehicle v1 = new Vehicle("Car", 20);
		 Vehicle v2 = new Vehicle("Bike", 10);
		 Vehicle v3 = new Vehicle("Cycle", 5);
		 System.out.println("====Main Start ====");
		 
		 
		 v1.start();
		 v2.start();
		 v3.start();

	}

}

