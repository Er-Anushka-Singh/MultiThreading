package raceCondition.Solutions.ReentrantLock;

import java.util.concurrent.locks.*;

public class Counter3 {
	
	Lock l = new ReentrantLock();
	private volatile int count =0;
	
	
	public void increament() {
		l.lock();
		try {
			count++;
		}finally {
			l.unlock();
		}
	}
	
	public int getCount() {
		return count;
	}
	

}

