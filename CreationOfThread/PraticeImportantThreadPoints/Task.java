package CreationOfThread.PraticeImportantThreadPoints;

public class Task extends Thread{
	String name;
	
	Task(String name){
		this.name=name;
	}
	public void run() {
		System.out.println(name+"Thread has been started execution !");
		for(int i=1;i<=100; i++)
			System.out.println(name+" Thread has been started execution ! "+i);
		System.out.println(name+" Thread has completed the execution !");
	}

}

