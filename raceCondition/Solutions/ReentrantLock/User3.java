package raceCondition.Solutions.ReentrantLock;



public class User3 extends Thread {
	
	String name;
	Counter3 c;
	int n;
	
	User3(String name, Counter3 c , int n){
		this.name=name;
		this.c=c;
		this.n=n;
		
	}
	
	public void run() {
		int i;
		for( i=1 ; i<=n;i++) 
			c.increament();
		System.out.println(name+" has ended at : "+i);
	}

}

