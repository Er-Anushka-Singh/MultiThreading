package CreationOfThread.PraticeImportantThreadPoints;


public class OrderDriver {

	public static void main(String[] args) {
		
		Order o1 = new Order("Food Order");
		Order o2 = new Order("Quick Order");
		Order o3 =new Order("Grocecy Order");
		
		
		
		o1.start();
		o2.start();
		o3.start();
		
		o1.interrupt();

	}

}
