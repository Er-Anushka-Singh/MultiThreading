package multiThreading;

public class Task extends Thread{
	
	String name;
	
	Task(String name){
		this.name=name;
	}
	
	public void run() {
		System.out.println(name+" Thread has started execution !");
		
		for(int i=1; i<=100000; i++) {
			System.out.println(name+" Thread is under execution ! "+i);
			System.out.println(name+" Thread has completed the execution !");
		}
	}

}
