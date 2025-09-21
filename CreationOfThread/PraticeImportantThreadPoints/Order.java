package CreationOfThread.PraticeImportantThreadPoints;


public class Order extends Thread{
	String name;
	
	Order(String name){
		this.name=name;
	}
	
	public void run()  {
		System.out.println(name+" Thread has started and under process !");
		Thread.yield();
		try {
		Thread.sleep(5000);
		}catch(InterruptedException e) {
			System.out.println("I'am "+name+" and I'm Interrupted! I'm Sad But now I will Work!");
		}
		System.out.println(name+" Thread has complete the execution ! "); 
	}

}
