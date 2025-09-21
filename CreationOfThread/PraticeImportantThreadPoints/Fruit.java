package CreationOfThread.PraticeImportantThreadPoints;



public class Fruit extends Thread{
	String name;
	double price;
	
	Fruit(String name, double price){
		this.name=name;
		this.price=price;
	}
	
	public void run() {
		System.out.println("Thread "+name+" has Started !");
		System.out.println("Details of "+name+" Thread is : "+Thread.currentThread());
		System.out.println("Name of "+name+" is : "+getName());
	}

}
