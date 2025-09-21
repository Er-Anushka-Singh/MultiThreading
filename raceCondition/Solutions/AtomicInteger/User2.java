package raceCondition.Solutions.AtomicInteger;


public class User2 extends Thread{
	
	String name;
	Counter2 c;
	int n;
	
	User2(String name , Counter2 c, int n){
		this.name=name;
		this.c=c;
		this.n=n;
	}
	
	public void run() {
		for(int i=1; i<=n;i++)
			c.increment();
	}

}
