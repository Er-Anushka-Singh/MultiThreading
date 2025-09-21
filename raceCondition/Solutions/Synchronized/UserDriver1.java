package raceCondition.Solutions.Synchronized;


public class UserDriver1 {

	public static void main(String[] args) throws InterruptedException {
		
		Counter1 c1= new Counter1();
		
		User1 u1 = new User1("Mohan" ,c1 , 2000);
		User1 u2= new User1("Sohan",c1,800);
		User1 u3 = new User1("Ram", c1, 1000);
		
		u1.start();
		u2.start();
		u3.start();
		
		u1.join();
		u2.join();
		u3.join();
		
		/*
		 *  Here , the issue solved by using synchronized method or block  .It will count consistant manner
		 *  but by method or block  this program become slow.
		 *  
		 *   Many way to improve the program
		 *   1) ReentrantLock
		 *   2) AtomicInteger
		 *   etc.
		 */
		
		
		System.out.println("Final count is : "+c1.getCount());

	}

}
