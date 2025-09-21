package CreationOfThread.Thread;
import java.lang.*;

public class Vehicle extends Thread{
	String name;
	int distance;
	
	Vehicle(){
		
	}
	
	Vehicle(String name , int distance){
		this.name=name;
		this.distance=distance;
	}
	public void run() {
		driver();
	}

	public void driver() {
		System.out.println("======"+name+"has started ! =====");
		for (int i = 1 ; i<=distance;i++) {
		   System.out.println(name+" has travelled "+i + "Km");	
		}
	}
}
