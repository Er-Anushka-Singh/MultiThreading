package ThreadPool;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Driver {
	public static void main(String[] args) {
		
		Task t1 = new Task("cook");
		Task t2 = new Task("clean");
		Task t3 = new Task("serve");
		Task t4 = new Task("cook");
		Task t5 = new Task("serve");
		Task t6 = new Task("cook");
		Task t7 = new Task("clean");
		Task t8 = new Task("clean");
		Task t9 = new Task("cook");
		Task t10 = new Task("server");
		
		ExecutorService executor= Executors.newFixedThreadPool(3);
		executor.execute(t1);
		executor.execute(t2);
		executor.execute(t3);
		executor.execute(t4);
		executor.execute(t5);
		executor.execute(t6);
		executor.execute(t7);
		executor.execute(t8);
		executor.execute(t9);
		executor.execute(t10);
		
		executor.shutdown();
		
//		t1.start();
//		t2.start();t3.start();t4.start();t5.start();t6.start();t7.start();
//		t8.start();t9.start();t10.start();
		
	}

}
