package interThreadCommunication;
import java.util.*;

public class ResourceBuffer {
	
	Queue<Integer> q1 = new LinkedList<>();
	private final int CAPACITY=5;
	
	public synchronized void producer(int val) throws InterruptedException {
		while(q1.size()==CAPACITY) {
			wait();
		}
		q1.offer(val);
		notifyAll();
		System.out.println("Producer has added and Total are : "+q1.size());
	}
	
	public synchronized void consumer() throws InterruptedException {
		while(q1.isEmpty()) {
			wait();
		}
		int val=q1.poll();
		notifyAll();
		System.out.println("Consumer has consumed "+val+" and total Items left are : "+q1.size() );
	}

}
