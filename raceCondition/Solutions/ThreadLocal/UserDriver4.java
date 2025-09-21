package raceCondition.Solutions.ThreadLocal;


public class UserDriver4 {
	public static void main(String[] args) throws InterruptedException {
		
		Counter4 c1 = new Counter4();
		
		User4 u1 = new User4("Mohan", c1,1000);
		User4 u2 = new User4("Rohan", c1,800);
		User4 u3 = new User4("Sohan", c1,2000);

		u1.start();
		u2.start();
		u3.start();
		
		u1.join();
		u2.join();
		u3.join();
		
		System.out.println("Final count is : "+c1.getCount());

	}

}
