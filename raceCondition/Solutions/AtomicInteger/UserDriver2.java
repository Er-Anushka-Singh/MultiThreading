package raceCondition.Solutions.AtomicInteger;



public class UserDriver2 {

	public static void main(String[] args) throws InterruptedException {
		
		Counter2 c1 = new Counter2();
		
		User2 u1 = new User2("Mohan", c1,2000);
		User2 u2 = new User2("Sohan", c1 ,1000);
		User2 u3 = new User2("Ram",c1 ,800);
		
		
		u1.start();
		u2.start();
		u3.start();
		
		u1.join();
		u2.join();
		u3.join();
		
		System.out.println("Final count is : "+c1.getCount());

	}

}
