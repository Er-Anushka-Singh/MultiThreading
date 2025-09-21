package CreationOfThread.Runnable;  

public class Vehicle implements Runnable {
	String name;
	int distance;
	
	Vehicle(){
		
	}
	Vehicle(String name , int distance){
		this.name=name;
		this.distance=distance;
	}
	
	public void run() {
		drive();
	}

	public void drive() {
		System.out.println(name+" has started !... to travel "+distance +" Km");
		for(int i=1; i<= distance ; i++) {
			System.out.println(name+ "has travelled "+i +"Km");
		}
	}
}
