package raceCondition.Solutions.ThreadLocal;


public class User4 extends Thread {
	
	String name;
	Counter4 c;
	int n;
	
	User4(String name, Counter4 c , int n){
		this.name=name;
		this.c=c;
		this.n=n;
		
	}
	
	public void run() {
		int i;
		for( i=0 ; i<=n;i++) 
			c.increament();
		System.out.println(name+" has ended at : "+i);
	}

}
