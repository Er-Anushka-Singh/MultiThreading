package CreationOfThread.DaemonThread;


public class VehicleDriver2 {

	public static void main(String[] args) {
		Vehicle2 v1 = new Vehicle2("Car" , 50);
		Vehicle2 v2 = new Vehicle2("Bike", 6);
		Vehicle2 v3 = new Vehicle2("Cycle", 7);
		
		
		// Check the 
		
		
		// Set the Thread as a Daemon Thread
	    v1.setDaemon(true);
		v1.start();
		v2.start();
		v3.start();

	}

}
