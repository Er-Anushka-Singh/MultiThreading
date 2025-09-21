package raceCondition.Solutions.Synchronized;


public class User1 extends Thread {
	String name;
	Counter1 c;
	int n;
	
	User1(String name, Counter1 c, int n){
		this.name=name;
		this.c=c;
		this.n=n;
	}
	
	public void run() {
		for(int i=1;i<=n;i++)
			c.increament();
	}

	

}

