package multiThreading;

public class TaskDriver {

	public static void main(String[] args) {
		
		Task t1 = new Task("Ram");
		Task t2 =new Task("Gita");
		
		t1.start();
		t2.start();

	}

}
