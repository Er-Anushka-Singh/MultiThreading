package CreationOfThread.PraticeImportantThreadPoints;

public class TaskDriver {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("================Main starts===============");
		
		Task t1 = new Task("Developemnet");
		Task t2 =new Task("Testing");
		Task t3 = new Task("Deployment");
		Task t4 = new Task("Service");
		
		long start = System.currentTimeMillis();
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
	     t1.join();
	     t2.join();
	     t3.join();
	     t4.join();
		
		long end= System.currentTimeMillis();
		long diff= end-start;
		System.out.println("========Main Ends===== total time used is : "+diff+" milisecond");

	}

}

