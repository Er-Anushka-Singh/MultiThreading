package CreationOfThread.DaemonThread;


public class Vehicle2 extends Thread {
	String name;
	int distance;
	
	Vehicle2(){
		
	}

	Vehicle2(String name , int distance){
		this.name =name;
		this.distance=distance;
	}
	
	public void  run() {
		drive();
	}
	
	public void drive() {
		System.out.println(name+" has started !..");
		for(int i=1; i<= distance ; i++) {
			System.out.println(name+ " has travelled "+i+" Km");
		}
	}
}

