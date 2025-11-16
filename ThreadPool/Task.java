package ThreadPool;

public class Task extends Thread{

	String name;
	Task(String name){
		this.name=name;
	}
	
	public void run() {
		System.out.println(name+" Thread is being executed by : "+Thread.currentThread().getName());
	}
}
