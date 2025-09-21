package raceCondition.Solutions.Synchronized;

public class Counter1 {

	private volatile int count =0;
	
	/*
	public  synchronized void increament() {
		count++;
	}
	
	*/
	
	public void increament() {
		synchronized (this) {
			count++;
		}
	}
	
	public int getCount() {
		return count;
	}
}

