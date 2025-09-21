package CreationOfThread.PraticeImportantThreadPoints;


public class FruitProgram {
	public static void main(String []agrs) {
		Fruit f1 = new Fruit("Mango",100.0);
		Fruit f2= new Fruit("Banana", 200.0);
		Fruit f3 = new Fruit("Apple",120.0);
		
	   System.out.println("Current Thread is : "+Thread.currentThread());
		
		// Details of any thread
		System.out.println("Current Thread Name is : "+Thread.currentThread().getName());
		
		// Now we can change the Thread name by using setName()
		Thread.currentThread().setName("Rashi");
		System.out.println("Current Thread Name set by setName method : "+Thread.currentThread().getName());
		
		// We can get Id by calling method getId()
		System.out.println("Current Thread Id : "+Thread.currentThread().getId());
		
		
		// Set priority accoding to you
		System.out.println("Current Thread Priority is : "+Thread.currentThread().getPriority());
		Thread.currentThread().setPriority(10);
		System.out.println("Current Thread Priority set by setPriority method is: "+Thread.currentThread().getPriority());
		System.out.println(Thread.currentThread().isDaemon());
		
		System.out.println("============================================");
		
		
		//Thread reference  --> It will provide complete information about thread in string formate
		System.out.println(f1);
		System.out.println(f2);
		System.out.println(f3);
		
		
		System.out.println("====================================");
		
		
		f1.start();
		f2.start();
		f3.start();
		
				
		
	}

}

