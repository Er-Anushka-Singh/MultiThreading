package raceCondition.Solutions.ReentrantLock;


public class UserDriver3 {

	public static void main(String[] args) throws InterruptedException {
		
		Counter3 c1 = new Counter3();
		
		User3 u1 = new User3("Mohan", c1,1000);
		User3 u2 = new User3("Rohan", c1,800);
		User3 u3 = new User3("Sohan", c1,2000);

		u1.start();
		u2.start();
		u3.start();
		
		u1.join();
		u2.join();
		u3.join();
		
		System.out.println("Final count is : "+c1.getCount());

	}

}
